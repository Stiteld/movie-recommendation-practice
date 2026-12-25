package com.example.movie.entity;

public class Movie {
    private Integer id;          // 电影编号，唯一标识
    private String name;         // 电影名称
    private String englishName;  // 外文名/别名，可为空
    private String category;     // 电影类型：科幻 / 动作 / 喜剧 / 爱情 / 动画 / 悬疑
    private String director;     // 导演
    private String actors;       // 主演
    private String releaseDate;  // 上映日期
    private String description;  // 电影简介
    private Double rating;       // 评分，满分 10 分
    private String cover;        // 封面配色：purple / blue / teal / amber / coral / green
    private String image;        // 海报图地址，留空时使用 cover 对应的渐变占位封面
    private String banner;       // 首页轮播背景剧照地址，留空时回退到海报图
    private String watchUrl;     // 观影跳转链接，留空时按片名跳转到视频平台搜索
    private int views;           // 浏览次数
    private int likes;           // 想看/点赞数
    private int userRatingSum;   // 用户打分总和（1~10）
    private int userRatingCount; // 用户打分人数

    public Movie() {
    }

    public Movie(Integer id, String name, String englishName, String category, String director,
                 String actors, String releaseDate, String description, Double rating,
                 String cover, String image, String banner) {
        this.id = id;
        this.name = name;
        this.englishName = englishName;
        this.category = category;
        this.director = director;
        this.actors = actors;
        this.releaseDate = releaseDate;
        this.description = description;
        this.rating = rating;
        this.cover = cover;
        this.image = image;
        this.banner = banner;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getActors() {
        return actors;
    }

    public void setActors(String actors) {
        this.actors = actors;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getBanner() {
        return banner;
    }

    public void setBanner(String banner) {
        this.banner = banner;
    }

    // 轮播图地址：优先背景剧照，其次海报
    public String getBannerOrImage() {
        if (banner != null && !banner.trim().isEmpty()) {
            return banner;
        }
        return image;
    }

    public String getWatchUrl() {
        return watchUrl;
    }

    public void setWatchUrl(String watchUrl) {
        this.watchUrl = watchUrl;
    }

    // 观影链接：优先管理员填写的地址，否则按片名跳转腾讯视频搜索
    public String getWatchLink() {
        if (watchUrl != null && !watchUrl.trim().isEmpty()) {
            return watchUrl.trim();
        }
        try {
            // 用字符串 "UTF-8" 的重载（Java 1.4 起就有），兼容 JDK 8；Charset 重载是 Java 10 才加的
            return "https://v.qq.com/x/search/?q="
                    + java.net.URLEncoder.encode(name == null ? "" : name, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 编码不受支持", e); // 任何 JDK 都支持 UTF-8，不会走到这里
        }
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public int getUserRatingSum() {
        return userRatingSum;
    }

    public void setUserRatingSum(int userRatingSum) {
        this.userRatingSum = userRatingSum;
    }

    public int getUserRatingCount() {
        return userRatingCount;
    }

    public void setUserRatingCount(int userRatingCount) {
        this.userRatingCount = userRatingCount;
    }

    // 用户平均分，保留一位小数；无人打分时返回 null
    public Double getUserRatingAvg() {
        if (userRatingCount == 0) {
            return null;
        }
        return Math.round(userRatingSum * 10.0 / userRatingCount) / 10.0;
    }
}