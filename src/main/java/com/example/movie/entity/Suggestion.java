package com.example.movie.entity;

public class Suggestion {
    private Integer id;       // 建议编号
    private String nickname;  // 使用者昵称
    private String content;   // 建议内容：希望上架的电影等
    private String time;      // 提交时间，格式 yyyy-MM-dd HH:mm
    private boolean handled;  // 管理员是否已处理

    public Suggestion() {
    }

    public Suggestion(Integer id, String nickname, String content, String time, boolean handled) {
        this.id = id;
        this.nickname = nickname;
        this.content = content;
        this.time = time;
        this.handled = handled;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public boolean isHandled() {
        return handled;
    }

    public void setHandled(boolean handled) {
        this.handled = handled;
    }
}