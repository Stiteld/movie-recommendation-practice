package com.example.movie.entity;

public class MovieComment {
    private Integer id;       // 评论编号
    private Integer movieId;  // 所属电影编号
    private String nickname;  // 昵称
    private String content;   // 评论内容，可包含表情
    private String time;      // 发布时间，格式 yyyy-MM-dd HH:mm
    private int likes;        // 点赞数

    public MovieComment() {
    }

    public MovieComment(Integer id, Integer movieId, String nickname, String content, String time) {
        this.id = id;
        this.movieId = movieId;
        this.nickname = nickname;
        this.content = content;
        this.time = time;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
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
}