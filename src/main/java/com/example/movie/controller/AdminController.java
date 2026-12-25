package com.example.movie.controller;

import com.example.movie.entity.CommentStore;
import com.example.movie.entity.Movie;
import com.example.movie.entity.MovieComment;
import com.example.movie.entity.MovieStore;
import com.example.movie.entity.Suggestion;
import com.example.movie.entity.SuggestionStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class AdminController {
    private final MovieStore movieStore;
    private final CommentStore commentStore;
    private final SuggestionStore suggestionStore;

    public AdminController(MovieStore movieStore, CommentStore commentStore, SuggestionStore suggestionStore) {
        this.movieStore = movieStore;
        this.commentStore = commentStore;
        this.suggestionStore = suggestionStore;
    }

    // 后台登录校验：未登录返回 false
    private boolean isLogin(HttpSession session) {
        return session.getAttribute("loginUser") != null;
    }

    // 后台公共数据：统计、意见窗口、评论管理
    private void fillCommon(Model model) {
        List<Movie> all = movieStore.findAll();
        List<Suggestion> suggestions = suggestionStore.findAll();
        long pending = suggestions.stream().filter(s -> !s.isHandled()).count();
        double avg = all.stream().filter(m -> m.getRating() != null)
                .mapToDouble(Movie::getRating).average().orElse(0);
        int totalViews = all.stream().mapToInt(Movie::getViews).sum();
        int totalLikes = all.stream().mapToInt(Movie::getLikes).sum();
        model.addAttribute("total", all.size());
        model.addAttribute("avgRating", Math.round(avg * 10) / 10.0);
        model.addAttribute("totalViews", totalViews);
        model.addAttribute("totalLikes", totalLikes);
        model.addAttribute("totalComments", commentStore.count());
        model.addAttribute("suggestions", suggestions);
        model.addAttribute("pendingCount", pending);
        model.addAttribute("categories", MovieStore.CATEGORIES);

        // 评论管理列表：附带电影名称
        List<Map<String, Object>> commentRows = new ArrayList<>();
        for (MovieComment c : commentStore.findAll()) {
            Movie m = movieStore.findById(c.getMovieId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", c.getId());
            row.put("movieId", c.getMovieId());
            row.put("movieName", m == null ? "（电影已删除）" : m.getName());
            row.put("nickname", c.getNickname());
            row.put("content", c.getContent());
            row.put("time", c.getTime());
            row.put("likes", c.getLikes());
            commentRows.add(row);
        }
        model.addAttribute("commentRows", commentRows);
    }

    // 后台管理页：电影列表 + 使用者意见小窗口 + 评论管理，q 为搜索关键字
    @GetMapping("/admin")
    public String admin(@RequestParam(required = false) String q, HttpSession session, Model model) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        List<Movie> movies = movieStore.findAll();
        String keyword = q == null ? "" : q.trim();
        if (!keyword.isEmpty()) {
            String lower = keyword.toLowerCase(Locale.ROOT);
            movies = movies.stream()
                    .filter(m -> contains(m.getName(), lower) || contains(m.getEnglishName(), lower)
                            || contains(m.getDirector(), lower) || contains(m.getActors(), lower)
                            || contains(m.getCategory(), lower))
                    .collect(Collectors.toList());
        }
        fillCommon(model);
        model.addAttribute("movies", movies);
        model.addAttribute("keyword", keyword);
        return "admin";
    }

    private boolean contains(String value, String lowerKeyword) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(lowerKeyword);
    }

    // 新增电影
    @PostMapping("/admin/add")
    public String add(@RequestParam String name,
                      @RequestParam(defaultValue = "") String englishName,
                      @RequestParam String category,
                      @RequestParam String director,
                      @RequestParam(defaultValue = "") String actors,
                      @RequestParam(defaultValue = "") String releaseDate,
                      @RequestParam(defaultValue = "") String description,
                      @RequestParam(defaultValue = "0") Double rating,
                      @RequestParam(defaultValue = "purple") String cover,
                      @RequestParam(defaultValue = "") String image,
                      @RequestParam(defaultValue = "") String banner,
                      @RequestParam(defaultValue = "") String watchUrl,
                      HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        Movie movie = new Movie(null, name.trim(), englishName.trim(), category, director.trim(),
                actors.trim(), releaseDate.trim(), description.trim(), clampRating(rating),
                cover, image.trim(), banner.trim());
        movie.setWatchUrl(watchUrl.trim());
        movieStore.add(movie);
        return "redirect:/admin";
    }

    // 打开编辑表单：复用后台页面
    @GetMapping("/admin/edit/{id}")
    public String editPage(@PathVariable Integer id, HttpSession session, Model model) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        Movie movie = movieStore.findById(id);
        if (movie == null) {
            return "redirect:/admin";
        }
        fillCommon(model);
        model.addAttribute("movie", movie);
        model.addAttribute("editing", true);
        model.addAttribute("movies", movieStore.findAll());
        model.addAttribute("keyword", "");
        return "admin";
    }

    // 保存修改：编号不允许通过表单更改
    @PostMapping("/admin/update")
    public String update(@RequestParam Integer id,
                         @RequestParam String name,
                         @RequestParam(defaultValue = "") String englishName,
                         @RequestParam String category,
                         @RequestParam String director,
                         @RequestParam(defaultValue = "") String actors,
                         @RequestParam(defaultValue = "") String releaseDate,
                         @RequestParam(defaultValue = "") String description,
                         @RequestParam(defaultValue = "0") Double rating,
                         @RequestParam(defaultValue = "purple") String cover,
                         @RequestParam(defaultValue = "") String image,
                         @RequestParam(defaultValue = "") String banner,
                         @RequestParam(defaultValue = "") String watchUrl,
                         HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        Movie old = movieStore.findById(id);
        if (old == null) {
            return "redirect:/admin";
        }
        Movie movie = new Movie(id, name.trim(), englishName.trim(), category, director.trim(),
                actors.trim(), releaseDate.trim(), description.trim(), clampRating(rating),
                cover, image.trim(), banner.trim());
        movie.setWatchUrl(watchUrl.trim());
        movieStore.update(movie);
        return "redirect:/admin";
    }

    // 删除电影，并联动清理该电影的评论
    @PostMapping("/admin/delete/{id}")
    public String delete(@PathVariable Integer id, HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        movieStore.deleteById(id);
        commentStore.deleteByMovieId(id);
        return "redirect:/admin";
    }

    // 评论管理：删除单条评论
    @PostMapping("/admin/comment/delete/{id}")
    public String deleteComment(@PathVariable Integer id, HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        commentStore.deleteById(id);
        return "redirect:/admin#comment-panel";
    }

    // 意见小窗口：标记已处理
    @PostMapping("/admin/suggestion/handle/{id}")
    public String handleSuggestion(@PathVariable Integer id, HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        suggestionStore.markHandled(id);
        return "redirect:/admin";
    }

    // 意见小窗口：删除建议
    @PostMapping("/admin/suggestion/delete/{id}")
    public String deleteSuggestion(@PathVariable Integer id, HttpSession session) {
        if (!isLogin(session)) {
            return "redirect:/login";
        }
        suggestionStore.deleteById(id);
        return "redirect:/admin";
    }

    // 评分限制在 0~10 分
    private Double clampRating(Double rating) {
        if (rating == null) {
            return 0.0;
        }
        return Math.max(0.0, Math.min(10.0, rating));
    }
}