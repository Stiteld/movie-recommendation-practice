package com.example.movie.entity;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MovieStore {
    // 导航栏的电影分类
    public static final List<String> CATEGORIES =
            Arrays.asList("科幻", "动作", "喜剧", "爱情", "动画", "悬疑", "剧情");

    // 内存容器：保存所有电影
    private final List<Movie> movies = new ArrayList<>();
    // 下一部电影的编号
    private int nextId = 21;

    // 预置 20 部电影
    public MovieStore() {
        movies.add(new Movie(1, "星际穿越", "Interstellar", "科幻", "克里斯托弗·诺兰",
                "马修·麦康纳 / 安妮·海瑟薇 / 杰西卡·查斯坦", "2014-11-12",
                "地球环境恶化，粮食危机迫在眉睫。前宇航员库珀告别女儿，与小队穿越土星附近的虫洞，"
                        + "在遥远星系中寻找人类的新家园。时间与引力成为最残酷的敌人，而爱是唯一能穿越维度的力量。",
                9.4, "purple", "images/poster-interstellar.jpg", "images/backdrop-interstellar.jpg"));
        movies.add(new Movie(2, "盗梦空间", "Inception", "科幻", "克里斯托弗·诺兰",
                "莱昂纳多·迪卡普里奥 / 约瑟夫·高登-莱维特 / 艾伦·佩吉", "2010-09-01",
                "造梦师柯布带领团队潜入他人梦境窃取机密。为了回家与孩子团聚，他接下最后一单任务："
                        + "不是偷走想法，而是在目标人物的多层梦境深处植入一个想法。",
                9.3, "blue", "images/poster-inception.jpg", "images/backdrop-inception.jpg"));
        movies.add(new Movie(3, "流浪地球2", "The Wandering Earth II", "科幻", "郭帆",
                "吴京 / 刘德华 / 李雪健", "2023-01-22",
                "太阳危机迫近，人类提出移山计划，建造万座行星发动机推动地球离开太阳系。"
                        + "在月球坠落危机与数字生命之争中，无数普通人用牺牲为文明续命。",
                8.3, "blue", "images/poster-wandering-earth.jpg", "images/backdrop-wandering-earth.jpg"));
        movies.add(new Movie(4, "让子弹飞", "Let the Bullets Fly", "喜剧", "姜文",
                "姜文 / 葛优 / 周润发", "2010-12-16",
                "北洋年间，土匪张麻子劫了买官上任的马邦德，冒名县长进入鹅城，与恶霸黄四郎斗智斗勇。"
                        + "一场关于公平与尊严的荒诞博弈，笑点与锋芒齐飞。",
                9.0, "amber", "images/poster-let-the-bullets-fly.jpg", "images/backdrop-let-the-bullets-fly.jpg"));
        movies.add(new Movie(5, "夏洛特烦恼", "Goodbye Mr. Loser", "喜剧", "闫非 / 彭大魔",
                "沈腾 / 马丽 / 尹正", "2015-09-30",
                "在初恋的婚礼上喝得酩酊大醉的夏洛，一觉梦回高中时代。他抄袭未来的金曲成为巨星，"
                        + "却在纸醉金迷中弄丢了真正爱他的马冬梅。梦醒之后，才懂珍惜眼前人。",
                7.8, "coral", "images/poster-goodbye-mr-loser.jpg", "images/backdrop-goodbye-mr-loser.jpg"));
        movies.add(new Movie(6, "泰坦尼克号", "Titanic", "爱情", "詹姆斯·卡梅隆",
                "莱昂纳多·迪卡普里奥 / 凯特·温斯莱特", "1998-04-03",
                "1912 年，豪华巨轮泰坦尼克号处女航。贵族少女露丝与穷画家杰克在船上相爱，"
                        + "冰山撞击让这场爱情经受生死考验。你跳，我也跳——影史最动人的誓言。",
                9.5, "teal", "images/poster-titanic.jpg", "images/backdrop-titanic.jpg"));
        movies.add(new Movie(7, "情书", "Love Letter", "爱情", "岩井俊二",
                "中山美穗 / 丰川悦司 / 柏原崇", "1995-03-25",
                "渡边博子给逝去的未婚夫寄出一封通往天国的信，却收到同名女孩藤井树的回信。"
                        + "一封封书信揭开少年时代未曾说出口的暗恋，雪国小樽的冬天因此温柔起来。",
                8.9, "green", "images/poster-love-letter.jpg", "images/backdrop-love-letter.jpg"));
        movies.add(new Movie(8, "千与千寻", "Spirited Away", "动画", "宫崎骏",
                "柊瑠美 / 入野自由 / 夏木真理", "2019-06-21",
                "少女千寻误入神灵世界，父母因贪吃变成猪。她在汤婆婆的油屋打工，结识白龙与无脸男，"
                        + "用善良与勇气找回自己的名字，也救回了父母。宫崎骏的奇幻成长寓言。",
                9.4, "coral", "images/poster-spirited-away.jpg", "images/backdrop-spirited-away.jpg"));
        movies.add(new Movie(9, "哪吒之魔童降世", "Ne Zha", "动画", "饺子",
                "吕艳婷 / 囧森瑟夫 / 瀚墨", "2019-07-26",
                "本应灵珠转世的哪吒阴差阳错成了魔丸，被陈塘关百姓视为妖怪。面对三年后的天劫，"
                        + "他喊出我命由我不由天，与敖丙一起逆天改命。国漫里程碑之作。",
                8.4, "coral", "images/poster-ne-zha.jpg", "images/backdrop-ne-zha.jpg"));
        movies.add(new Movie(10, "看不见的客人", "The Invisible Guest", "悬疑", "奥里奥尔·保罗",
                "马里奥·卡萨斯 / 阿娜·瓦格纳 / 何塞·科罗纳多", "2017-01-06",
                "企业家多里亚在密室中醒来，情人死在身边，自己成了头号嫌疑人。他与金牌律师在开庭前"
                        + "三小时梳理证词，谎言层层剥开，真相在最后一次反转中令人脊背发凉。",
                8.8, "purple", "images/poster-invisible-guest.jpg", "images/backdrop-invisible-guest.jpg"));
        movies.add(new Movie(11, "疯狂的麦克斯4：狂暴之路", "Mad Max: Fury Road", "动作", "乔治·米勒",
                "汤姆·哈迪 / 查理兹·塞隆", "2015-05-15",
                "末世废土，水与汽油即是权力。麦克斯与叛逃的弗瑞奥萨指挥官驾驶武装运输车穿越沙漠，"
                        + "护送五位女性奔向绿洲。两小时的狂飙追逐，实拍特技的巅峰。",
                8.6, "amber", "images/poster-fury-road.jpg", "images/backdrop-fury-road.jpg"));
        movies.add(new Movie(12, "谍影重重3", "The Bourne Ultimatum", "动作", "保罗·格林格拉斯",
                "马特·达蒙 / 朱丽娅·斯蒂尔斯 / 大卫·斯特雷泽恩", "2007-08-03",
                "失忆特工伯恩循着记忆碎片横跨莫斯科、巴黎、伦敦与纽约，追查黑石楠计划的真相。"
                        + "手持摄影与凌厉剪辑重新定义了动作片，最终他在哈德逊河找回自己的名字。",
                8.7, "teal", "images/poster-bourne-ultimatum.jpg", "images/backdrop-bourne-ultimatum.jpg"));
        movies.add(new Movie(13, "肖申克的救赎", "The Shawshank Redemption", "剧情", "弗兰克·德拉邦特",
                "蒂姆·罗宾斯 / 摩根·弗里曼", "1994-09-10",
                "银行家安迪蒙冤入狱，在肖申克监狱度过十九年。他用一把小石锤和一张海报凿出通往自由的隧道，"
                        + "也教会狱友：希望是好事，也许是人间至善，而美好的事物永不消逝。",
                9.7, "blue", "images/poster-shawshank.jpg", "images/backdrop-shawshank.jpg"));
        movies.add(new Movie(14, "阿甘正传", "Forrest Gump", "剧情", "罗伯特·泽米吉斯",
                "汤姆·汉克斯 / 罗宾·怀特 / 加里·西尼斯", "1994-06-23",
                "智商只有 75 的阿甘，凭着一股傻劲跑过橄榄球场、越战战场和乒乓外交，跑成传奇。"
                        + "人生就像一盒巧克力，你永远不知道下一颗是什么味道。",
                9.5, "green", "images/poster-forrest-gump.jpg", "images/backdrop-forrest-gump.jpg"));
        movies.add(new Movie(15, "霸王别姬", "Farewell My Concubine", "剧情", "陈凯歌",
                "张国荣 / 张丰毅 / 巩俐", "1993-01-01",
                "程蝶衣与段小楼自小学戏，一出《霸王别姬》唱尽半个世纪的悲欢。不疯魔不成活，"
                        + "戏里戏外的虞姬与霸王，在时代洪流中走向各自的结局。华语电影的不朽丰碑。",
                9.6, "coral", "images/poster-farewell-my-concubine.jpg", "images/backdrop-farewell-my-concubine.jpg"));
        movies.add(new Movie(16, "疯狂动物城", "Zootopia", "动画", "拜伦·霍华德 / 瑞奇·摩尔",
                "金妮弗·古德温 / 杰森·贝特曼", "2016-03-04",
                "兔子朱迪立志成为动物城第一位兔子警官，却只被派去贴罚单。她与狐狸尼克联手，"
                        + "在 48 小时内破解一桩失踪案，也撕开了这座乌托邦城市隐藏的偏见与阴谋。",
                9.2, "teal", "images/poster-zootopia.jpg", "images/backdrop-zootopia.jpg"));
        movies.add(new Movie(17, "寻梦环游记", "Coco", "动画", "李·昂克里奇",
                "安东尼·冈萨雷斯 / 盖尔·加西亚·贝纳尔", "2017-11-24",
                "男孩米格怀揣音乐梦想，却在亡灵节意外闯入亡灵之地。他与落魄乐手埃克托一起寻找歌神，"
                        + "也揭开了家族的秘密。真正的死亡，是世界上再没有一个人记得你。",
                9.1, "amber", "images/poster-coco.jpg", "images/backdrop-coco.jpg"));
        movies.add(new Movie(18, "七宗罪", "Se7en", "悬疑", "大卫·芬奇",
                "布拉德·皮特 / 摩根·弗里曼 / 凯文·史派西", "1995-09-22",
                "暴食、贪婪、懒惰、嫉妒、骄傲、淫欲、愤怒——凶手按七宗罪逐一施刑。"
                        + "老少两位警探在连绵阴雨中追凶，结局的盒子成为影史最黑暗的瞬间之一。",
                8.8, "purple", "images/poster-se7en.jpg", "images/backdrop-se7en.jpg"));
        movies.add(new Movie(19, "消失的爱人", "Gone Girl", "悬疑", "大卫·芬奇",
                "本·阿弗莱克 / 裴淳华", "2014-09-26",
                "结婚五周年当天，妻子艾米离奇失踪，种种线索把嫌疑指向丈夫尼克。"
                        + "日记、媒体与谎言交织，一场婚姻暗黑面的博弈层层反转，令人不寒而栗。",
                8.7, "blue", "images/poster-gone-girl.jpg", "images/backdrop-gone-girl.jpg"));
        movies.add(new Movie(20, "功夫", "Kung Fu Hustle", "喜剧", "周星驰",
                "周星驰 / 元华 / 元秋 / 黄圣依", "2004-12-23",
                "小混混阿星一心想加入斧头帮，却在猪笼城寨见识了深藏不露的武林高手。"
                        + "如来神掌破空而出，哑女棒棒糖甜过江湖。周星驰无厘头与硬桥硬马功夫的完美结合。",
                8.8, "amber", "images/poster-kung-fu-hustle.jpg", "images/backdrop-kung-fu-hustle.jpg"));
    }

    // 新增电影
    public synchronized void add(Movie movie) {
        movie.setId(nextId++);
        movies.add(movie);
    }

    // 修改电影：编号不允许通过表单更改；保留互动数据
    public synchronized boolean update(Movie movie) {
        if (movie == null || movie.getId() == null) {
            return false;
        }
        for (int i = 0; i < movies.size(); i++) {
            Movie old = movies.get(i);
            if (movie.getId().equals(old.getId())) {
                movie.setViews(old.getViews());
                movie.setLikes(old.getLikes());
                movie.setUserRatingSum(old.getUserRatingSum());
                movie.setUserRatingCount(old.getUserRatingCount());
                movies.set(i, movie);
                return true;
            }
        }
        return false;
    }

    // 删除电影
    public synchronized boolean deleteById(Integer id) {
        if (id == null) {
            return false;
        }
        return movies.removeIf(movie -> id.equals(movie.getId()));
    }

    // 查询所有电影
    public synchronized List<Movie> findAll() {
        return new ArrayList<>(movies);
    }

    // 按分类查询；分类为空或“全部”时返回所有
    public synchronized List<Movie> findByCategory(String category) {
        if (category == null || category.trim().isEmpty() || "全部".equals(category)) {
            return findAll();
        }
        return movies.stream()
                .filter(movie -> category.equals(movie.getCategory()))
                .collect(Collectors.toList());
    }

    // 根据编号查询电影，找不到时返回 null
    public synchronized Movie findById(Integer id) {
        if (id == null) {
            return null;
        }
        for (Movie movie : movies) {
            if (id.equals(movie.getId())) {
                return movie;
            }
        }
        return null;
    }

    // 评分最高的 n 部电影，用于首页轮播与高分榜
    public synchronized List<Movie> topRated(int n) {
        return movies.stream()
                .sorted(Comparator.comparing(Movie::getRating,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(n)
                .collect(Collectors.toList());
    }

    // 同类推荐：同分类、排除自身，按评分取前 n 部
    public synchronized List<Movie> recommend(Integer id, int n) {
        Movie self = findById(id);
        if (self == null) {
            return new ArrayList<>();
        }
        return movies.stream()
                .filter(m -> !m.getId().equals(id) && self.getCategory().equals(m.getCategory()))
                .sorted(Comparator.comparing(Movie::getRating,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(n)
                .collect(Collectors.toList());
    }

    // 浏览次数 +1
    public synchronized void incrementViews(Integer id) {
        Movie movie = findById(id);
        if (movie != null) {
            movie.setViews(movie.getViews() + 1);
        }
    }

    // 想看/点赞 +1
    public synchronized void like(Integer id) {
        Movie movie = findById(id);
        if (movie != null) {
            movie.setLikes(movie.getLikes() + 1);
        }
    }

    // 用户打分（1~10），累加到平均分
    public synchronized void rate(Integer id, int score) {
        Movie movie = findById(id);
        if (movie != null) {
            movie.setUserRatingSum(movie.getUserRatingSum() + score);
            movie.setUserRatingCount(movie.getUserRatingCount() + 1);
        }
    }
}