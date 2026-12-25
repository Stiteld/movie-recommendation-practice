package com.example.movie.entity;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CommentStore {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final List<MovieComment> comments = new ArrayList<>();
    private int nextId = 5;

    // 预置几条示例评论
    public CommentStore() {
        comments.add(new MovieComment(1, 1, "星河旅人", "看完直接失眠，玉米地追无人机那段太震撼了 😭", "2026-12-20 21:15"));
        comments.add(new MovieComment(2, 1, "引力弹弓", "不要温和地走进那个良夜。诺兰把物理拍成了诗 👍", "2026-12-21 10:02"));
        comments.add(new MovieComment(3, 6, "Rose的木板", "You jump, I jump. 每年都要重看一遍 ❤️", "2026-12-22 19:40"));
        comments.add(new MovieComment(4, 8, "无脸男本男", "白龙和千寻在天上飞的那段配乐一响就泪目 🥹", "2026-12-23 09:30"));
    }

    // 新增评论，返回带编号和时间的评论
    public synchronized MovieComment add(Integer movieId, String nickname, String content) {
        MovieComment comment = new MovieComment(nextId++, movieId, nickname, content,
                LocalDateTime.now().format(FORMAT));
        comments.add(comment);
        return comment;
    }

    // 查询某部电影的全部评论，新的在前
    public synchronized List<MovieComment> findByMovieId(Integer movieId) {
        List<MovieComment> result = comments.stream()
                .filter(c -> c.getMovieId().equals(movieId))
                .collect(Collectors.toList());
        java.util.Collections.reverse(result);
        return result;
    }

    // 删除某部电影的全部评论（电影被删除时联动清理）
    public synchronized void deleteByMovieId(Integer movieId) {
        comments.removeIf(c -> c.getMovieId().equals(movieId));
    }

    // 删除单条评论
    public synchronized boolean deleteById(Integer id) {
        return comments.removeIf(c -> c.getId().equals(id));
    }

    // 评论点赞 +1
    public synchronized void like(Integer id) {
        for (MovieComment comment : comments) {
            if (comment.getId().equals(id)) {
                comment.setLikes(comment.getLikes() + 1);
                return;
            }
        }
    }

    // 查询全部评论，新的在前（后台评论管理用）
    public synchronized List<MovieComment> findAll() {
        List<MovieComment> result = new ArrayList<>(comments);
        java.util.Collections.reverse(result);
        return result;
    }

    // 评论总数
    public synchronized int count() {
        return comments.size();
    }
}