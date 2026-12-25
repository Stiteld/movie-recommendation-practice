package com.example.movie.entity;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class SuggestionStore {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final List<Suggestion> suggestions = new ArrayList<>();
    private int nextId = 3;

    // 预置两条示例建议
    public SuggestionStore() {
        suggestions.add(new Suggestion(1, "老片爱好者", "强烈建议上架《肖申克的救赎》，希望可以在站内看到这部经典！",
                "2026-12-22 14:20", false));
        suggestions.add(new Suggestion(2, "动画迷小周", "想要《铃芽之旅》和《天空之城》，宫崎骏和新海诚都安排一下吧～",
                "2026-12-23 20:05", false));
    }

    // 新增建议
    public synchronized void add(String nickname, String content) {
        suggestions.add(new Suggestion(nextId++, nickname, content,
                LocalDateTime.now().format(FORMAT), false));
    }

    // 查询全部建议，新的在前
    public synchronized List<Suggestion> findAll() {
        List<Suggestion> result = new ArrayList<>(suggestions);
        Collections.reverse(result);
        return result;
    }

    // 标记已处理
    public synchronized boolean markHandled(Integer id) {
        for (Suggestion suggestion : suggestions) {
            if (suggestion.getId().equals(id)) {
                suggestion.setHandled(true);
                return true;
            }
        }
        return false;
    }

    // 删除建议
    public synchronized boolean deleteById(Integer id) {
        return suggestions.removeIf(s -> s.getId().equals(id));
    }
}