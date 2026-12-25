package com.example.movie.controller;

import com.example.movie.entity.CommentStore;
import com.example.movie.entity.Movie;
import com.example.movie.entity.MovieComment;
import com.example.movie.entity.MovieStore;
import com.example.movie.entity.SuggestionStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
public class MovieController {
    private final MovieStore movieStore;
    private final CommentStore commentStore;
    private final SuggestionStore suggestionStore;

    public MovieController(MovieStore movieStore, CommentStore commentStore, SuggestionStore suggestionStore) {
        this.movieStore = movieStore;
        this.commentStore = commentStore;
        this.suggestionStore = suggestionStore;
    }

    // 首页：分类导航 + 轮播大图 + 高分榜 + 搜索排序 + 电影罗列
    @GetMapping({"/", "/index"})
    public String index(@RequestParam(required = false) String category,
                        @RequestParam(required = false) String q,
                        @RequestParam(defaultValue = "default") String sort,
                        @RequestParam(required = false) String suggested,
                        Model model) {
        String active = (category == null || category.trim().isEmpty()) ? "全部" : category.trim();
        List<Movie> movies = movieStore.findByCategory(active);
        String keyword = q == null ? "" : q.trim();
        if (!keyword.isEmpty()) {
            String lower = keyword.toLowerCase(Locale.ROOT);
            movies = movies.stream()
                    .filter(m -> contains(m.getName(), lower) || contains(m.getEnglishName(), lower)
                            || contains(m.getDirector(), lower) || contains(m.getActors(), lower))
                    .collect(Collectors.toList());
        }
        switch (sort) {
            case "rating":
                movies.sort(Comparator.comparing(Movie::getRating,
                        Comparator.nullsLast(Comparator.reverseOrder())));
                break;
            case "date":
                movies.sort(Comparator.comparing(Movie::getReleaseDate,
                        Comparator.nullsLast(Comparator.reverseOrder())));
                break;
            case "hot":
                movies.sort(Comparator.comparingInt((Movie m) -> m.getViews() + m.getLikes() * 3).reversed());
                break;
            default:
                sort = "default";
        }
        model.addAttribute("movies", movies);
        model.addAttribute("categories", MovieStore.CATEGORIES);
        model.addAttribute("activeCategory", active);
        model.addAttribute("banners", movieStore.topRated(4));
        model.addAttribute("ranking", movieStore.topRated(5));
        model.addAttribute("total", movieStore.findAll().size());
        model.addAttribute("suggested", suggested != null);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        return "index";
    }

    private boolean contains(String value, String lowerKeyword) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(lowerKeyword);
    }

    // 详情页：封面、评分、主创信息、简介、用户打分、点赞、同类推荐、评论区
    @GetMapping("/movie/{id}")
    public String detail(@PathVariable Integer id, HttpSession session, Model model) {
        Movie movie = movieStore.findById(id);
        if (movie == null) {
            return "redirect:/";
        }
        movieStore.incrementViews(id);
        model.addAttribute("movie", movie);
        model.addAttribute("comments", commentStore.findByMovieId(id));
        model.addAttribute("categories", MovieStore.CATEGORIES);
        model.addAttribute("recommendations", movieStore.recommend(id, 4));
        model.addAttribute("liked", sessionSet(session, "likedMovies").contains(id));
        model.addAttribute("rated", sessionSet(session, "ratedMovies").contains(id));
        model.addAttribute("likedComments", sessionSet(session, "likedComments"));
        return "detail";
    }

    // 发布评论：昵称可留空，内容必填
    @PostMapping("/movie/{id}/comment")
    public String comment(@PathVariable Integer id,
                          @RequestParam(required = false) String nickname,
                          @RequestParam(required = false) String content,
                          HttpSession session,
                          Model model) {
        Movie movie = movieStore.findById(id);
        if (movie == null) {
            return "redirect:/";
        }
        String text = content == null ? "" : content.trim();
        if (text.isEmpty()) {
            model.addAttribute("movie", movie);
            model.addAttribute("comments", commentStore.findByMovieId(id));
            model.addAttribute("categories", MovieStore.CATEGORIES);
            model.addAttribute("recommendations", movieStore.recommend(id, 4));
            model.addAttribute("liked", sessionSet(session, "likedMovies").contains(id));
            model.addAttribute("rated", sessionSet(session, "ratedMovies").contains(id));
            model.addAttribute("likedComments", sessionSet(session, "likedComments"));
            model.addAttribute("commentError", "评论内容不能为空，写点什么再发布吧。");
            model.addAttribute("nickname", nickname);
            return "detail";
        }
        if (text.length() > 500) {
            text = text.substring(0, 500);
        }
        String name = (nickname == null || nickname.trim().isEmpty()) ? "匿名影迷" : nickname.trim();
        if (name.length() > 20) {
            name = name.substring(0, 20);
        }
        commentStore.add(id, name, text);
        return "redirect:/movie/" + id + "#comments";
    }

    // 想看/点赞：每个会话对同一部电影只计一次
    @PostMapping("/movie/{id}/like")
    public String like(@PathVariable Integer id, HttpSession session) {
        if (movieStore.findById(id) == null) {
            return "redirect:/";
        }
        Set<Integer> liked = sessionSet(session, "likedMovies");
        if (!liked.contains(id)) {
            movieStore.like(id);
            liked.add(id);
        }
        return "redirect:/movie/" + id;
    }

    // 用户打分 1~10：每个会话对同一部电影只评一次
    @PostMapping("/movie/{id}/rate")
    public String rate(@PathVariable Integer id,
                       @RequestParam(defaultValue = "0") Integer score,
                       HttpSession session) {
        if (movieStore.findById(id) == null) {
            return "redirect:/";
        }
        Set<Integer> rated = sessionSet(session, "ratedMovies");
        if (!rated.contains(id) && score >= 1 && score <= 10) {
            movieStore.rate(id, score);
            rated.add(id);
        }
        return "redirect:/movie/" + id;
    }

    // 评论点赞：每个会话对同一条评论只计一次
    @PostMapping("/movie/{id}/comment/{commentId}/like")
    public String likeComment(@PathVariable Integer id,
                              @PathVariable Integer commentId,
                              HttpSession session) {
        Set<Integer> liked = sessionSet(session, "likedComments");
        if (!liked.contains(commentId)) {
            commentStore.like(commentId);
            liked.add(commentId);
        }
        return "redirect:/movie/" + id + "#comments";
    }

    // 首页底部意见栏：建议管理员上架的电影
    @PostMapping("/suggestion")
    public String suggestion(@RequestParam(required = false) String nickname,
                             @RequestParam(required = false) String content) {
        String text = content == null ? "" : content.trim();
        if (text.isEmpty()) {
            return "redirect:/#suggest";
        }
        if (text.length() > 300) {
            text = text.substring(0, 300);
        }
        String name = (nickname == null || nickname.trim().isEmpty()) ? "热心用户" : nickname.trim();
        if (name.length() > 20) {
            name = name.substring(0, 20);
        }
        suggestionStore.add(name, text);
        return "redirect:/?suggested=1#suggest";
    }

    @SuppressWarnings("unchecked")
    private Set<Integer> sessionSet(HttpSession session, String key) {
        Set<Integer> set = (Set<Integer>) session.getAttribute(key);
        if (set == null) {
            set = new HashSet<>();
            session.setAttribute(key, set);
        }
        return set;
    }
}