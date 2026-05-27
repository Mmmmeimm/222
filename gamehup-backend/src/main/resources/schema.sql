CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `nickname` VARCHAR(50) NOT NULL,
    `avatar` VARCHAR(255),
    `email` VARCHAR(100),
    `phone` VARCHAR(20),
    `bio` TEXT,
    `game_preference` VARCHAR(255),
    `is_playmate` TINYINT(1) DEFAULT 0,
    `is_admin` TINYINT(1) DEFAULT 0,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `game_category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL UNIQUE,
    `icon` VARCHAR(255),
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `game_detail` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(100) NOT NULL UNIQUE,
    `category_id` BIGINT,
    `description` TEXT,
    `cover_image` VARCHAR(255),
    `release_date` DATE,
    `developer` VARCHAR(100),
    `status` TINYINT(1) DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`category_id`) REFERENCES `game_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `post_category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL UNIQUE,
    `icon` VARCHAR(255),
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `post_detail` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT,
    `category_id` BIGINT,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT NOT NULL,
    `images` TEXT,
    `likes` INT DEFAULT 0,
    `favorites` INT DEFAULT 0,
    `views` INT DEFAULT 0,
    `status` TINYINT(1) DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`category_id`) REFERENCES `post_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `comment` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `post_id` BIGINT,
    `user_id` BIGINT,
    `content` TEXT NOT NULL,
    `parent_id` BIGINT DEFAULT 0,
    `likes` INT DEFAULT 0,
    `status` TINYINT(1) DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`post_id`) REFERENCES `post_detail`(`id`),
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
);

CREATE TABLE IF NOT EXISTS `playmate_game_category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `name` VARCHAR(50) NOT NULL UNIQUE,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `playmate_rank_category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `game_category_id` BIGINT,
    `name` VARCHAR(50) NOT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`game_category_id`) REFERENCES `playmate_game_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `playmate_price_category` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `min_price` DECIMAL(10,2) NOT NULL,
    `max_price` DECIMAL(10,2) NOT NULL,
    `name` VARCHAR(50) NOT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS `playmate` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT UNIQUE,
    `game_category_id` BIGINT,
    `rank_category_id` BIGINT,
    `price_category_id` BIGINT,
    `price_per_hour` DECIMAL(10,2) NOT NULL,
    `order_count` INT DEFAULT 0,
    `bio` TEXT,
    `status` TINYINT(1) DEFAULT 1,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`game_category_id`) REFERENCES `playmate_game_category`(`id`),
    FOREIGN KEY (`rank_category_id`) REFERENCES `playmate_rank_category`(`id`),
    FOREIGN KEY (`price_category_id`) REFERENCES `playmate_price_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `playmate_application` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT UNIQUE,
    `game_category_id` BIGINT,
    `rank_category_id` BIGINT,
    `price_per_hour` DECIMAL(10,2) NOT NULL,
    `bio` TEXT,
    `proof_images` TEXT,
    `status` TINYINT(1) DEFAULT 0 COMMENT '0:待审核,1:通过,2:拒绝',
    `review_note` TEXT,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`game_category_id`) REFERENCES `playmate_game_category`(`id`),
    FOREIGN KEY (`rank_category_id`) REFERENCES `playmate_rank_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `order` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT,
    `playmate_id` BIGINT,
    `game_category_id` BIGINT,
    `hours` INT NOT NULL,
    `total_price` DECIMAL(10,2) NOT NULL,
    `status` TINYINT(1) DEFAULT 0 COMMENT '0:待确认,1:进行中,2:已完成,3:已取消',
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`playmate_id`) REFERENCES `playmate`(`id`),
    FOREIGN KEY (`game_category_id`) REFERENCES `playmate_game_category`(`id`)
);

CREATE TABLE IF NOT EXISTS `chat_room` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT,
    `playmate_id` BIGINT,
    `order_id` BIGINT,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`playmate_id`) REFERENCES `playmate`(`id`),
    FOREIGN KEY (`order_id`) REFERENCES `order`(`id`)
);

CREATE TABLE IF NOT EXISTS `chat_message` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `room_id` BIGINT,
    `sender_id` BIGINT,
    `content` TEXT NOT NULL,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`room_id`) REFERENCES `chat_room`(`id`),
    FOREIGN KEY (`sender_id`) REFERENCES `user`(`id`)
);

CREATE TABLE IF NOT EXISTS `post_favorite` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT,
    `post_id` BIGINT,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`post_id`) REFERENCES `post_detail`(`id`)
);

CREATE TABLE IF NOT EXISTS `post_like` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT,
    `post_id` BIGINT,
    `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (`user_id`) REFERENCES `user`(`id`),
    FOREIGN KEY (`post_id`) REFERENCES `post_detail`(`id`)
);

INSERT INTO `user` (`username`, `password`, `nickname`, `avatar`, `email`, `bio`, `is_admin`) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '管理员', '', 'admin@gamehub.com', '系统管理员', 1),
('player1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '游戏达人', '', 'player1@gamehub.com', '热爱游戏，分享攻略', 0),
('player2', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '竞技王者', '', 'player2@gamehub.com', '专注MOBA游戏', 0),
('player3', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '休闲玩家', '', 'player3@gamehub.com', '佛系游戏爱好者', 0),
('playmate1', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq', '最强王者小明', '', 'playmate1@gamehub.com', '王者荣耀王者段位，擅长打野位置', 0);

INSERT INTO `game_category` (`name`, `icon`) VALUES 
('RPG', '🎮'), ('MOBA', '⚔️'), ('FPS', '🔫'), ('策略', '🧠'), ('休闲', '😊'), ('卡牌', '🃏'), ('竞速', '🏎️'), ('模拟', '🏠');

INSERT INTO `game_detail` (`name`, `category_id`, `description`, `cover_image`, `release_date`, `developer`) VALUES 
('王者荣耀', 2, '一款多人在线战术竞技游戏，5v5对战模式，全球拥有数亿玩家', '', '2015-11-26', '腾讯'),
('原神', 1, '一款开放世界冒险游戏，探索提瓦特大陆，七大元素交互战斗', '', '2020-09-28', '米哈游'),
('绝地求生', 3, '一款大逃杀类游戏，百人竞技生存，战术射击体验', '', '2017-12-20', 'PUBG Corporation'),
('英雄联盟', 2, '一款多人在线战术竞技游戏，全球最火MOBA，150+英雄', '', '2011-09-22', 'Riot Games'),
('我的世界', 8, '一款沙盒建造游戏，无限创意空间，支持多人联机', '', '2011-11-18', 'Mojang'),
('炉石传说', 6, '一款集换式卡牌游戏，策略对战，魔兽世界观', '', '2014-03-11', 'Blizzard'),
('极品飞车', 7, '一款竞速游戏，极速狂飙体验，丰富的车辆改装', '', '2019-11-08', 'EA'),
('三国志', 4, '一款策略战棋游戏，三国风云，经典SLG玩法', '', '2019-01-10', '光荣特库摩'),
('和平精英', 3, '腾讯自研战术竞技手游，百人同场竞技，多种玩法模式', '', '2019-05-08', '腾讯'),
('DOTA2', 2, '经典MOBA游戏，复杂的英雄技能和战术配合', '', '2013-07-09', 'Valve'),
('塞尔达传说：王国之泪', 1, '任天堂开放世界大作，浮空岛探索，创造性玩法', '', '2023-05-12', 'Nintendo'),
('艾尔登法环', 1, '魂系RPG巅峰之作，广阔的开放世界，硬核战斗', '', '2022-02-25', 'FromSoftware'),
('CS2', 3, '经典射击游戏续作，全新引擎，电竞级竞技体验', '', '2023-09-27', 'Valve'),
('星露谷物语', 8, '休闲模拟经营游戏，农场生活，温馨治愈', '', '2016-02-26', 'ConcernedApe'),
('暗黑破坏神4', 1, 'ARPG经典续作，暗黑风格，丰富的职业Build', '', '2023-06-06', 'Blizzard'),
('Among Us', 5, '休闲社交推理游戏，找出内鬼，派对必备', '', '2018-06-15', 'Innersloth');

INSERT INTO `post_category` (`name`, `icon`) VALUES 
('游戏攻略', '📖'), ('玩家交流', '💬'), ('赛事讨论', '🏆'), ('杂谈闲聊', '☕'), ('游戏评测', '📝'), ('求助问答', '❓');

INSERT INTO `post_detail` (`user_id`, `category_id`, `title`, `content`, `likes`, `favorites`, `views`) VALUES 
(2, 1, '王者荣耀打野攻略：韩信快速刷野路线', '韩信作为一名高机动性的打野英雄，刷野效率至关重要。推荐路线：红buff -> 小鸟 -> 三猪 -> 蓝buff -> 蜥蜴 -> 暴君...', 156, 89, 2340),
(2, 1, '原神风神瞳全收集攻略', '风神瞳是提升冒险等阶的重要资源，本文整理了蒙德地区所有风神瞳的位置...', 89, 45, 1567),
(3, 2, '英雄联盟新版本强势英雄推荐', 'S14赛季更新后，这些英雄胜率大幅提升，快来看看有没有你的本命英雄...', 234, 156, 3456),
(4, 4, '大家平时喜欢玩什么游戏？', '想了解一下大家平时都玩什么游戏，有没有一起开黑的？', 45, 23, 567),
(2, 5, '原神新版本评测：枫丹值得入手吗？', '枫丹版本上线了，新地图、新角色、新剧情，本文带你全面了解...', 178, 89, 2134),
(3, 3, 'MSI总决赛预测：哪支战队能夺冠？', 'MSI季中赛即将开始，各大赛区强队云集，你看好哪支战队？', 67, 34, 890),
(4, 6, '求助：原神卡在风魔龙副本怎么办？', '打了好几次都过不去，有没有大佬指点一下？', 23, 12, 156),
(2, 2, '分享我的王者荣耀上分心得', '从钻石到王者只用了两周，分享一些上分技巧...', 145, 67, 1890),
(5, 1, '英雄联盟辅助攻略：如何做好视野控制', '视野是LOL中非常重要的一环，掌握插眼技巧能大大提升团队胜率...', 89, 56, 1234),
(2, 1, '原神胡桃培养攻略：武器圣遗物选择指南', '胡桃作为火系强力输出，正确的培养方向能发挥她的最大潜力...', 256, 134, 4567),
(3, 2, '和平精英刚枪技巧：提升你的枪法', '刚枪是和平精英的核心技巧，掌握这些方法让你成为刚枪王...', 178, 89, 2345),
(4, 4, '你最喜欢的游戏角色是谁？', '每个人心中都有一个最喜欢的游戏角色，分享一下吧！', 67, 34, 890),
(5, 5, '艾尔登法环评测：魂系游戏的新巅峰', 'FromSoftware的又一力作，开放世界与魂系玩法的完美结合...', 345, 189, 5678),
(2, 3, 'LPL夏季赛前瞻：哪支战队能夺冠？', '夏季赛即将开始，各战队阵容调整完毕，谁能最终问鼎？', 123, 67, 1567),
(3, 6, '求助：我的世界红石电路怎么搭？', '想学习红石电路，但不知道从哪里开始，求大佬指点', 45, 23, 345),
(4, 1, '王者荣耀对抗路攻略：抗压与支援技巧', '对抗路是抗压的位置，掌握这些技巧让你对线不再吃亏...', 98, 56, 1789),
(5, 2, '游戏里遇到坑队友怎么办？', '玩游戏难免遇到坑队友，分享一下你的处理方式...', 78, 45, 1123),
(2, 4, '盘点那些让人难忘的游戏剧情', '有些游戏剧情让人久久不能忘怀，来分享一下吧！', 134, 78, 2345);

INSERT INTO `comment` (`post_id`, `user_id`, `content`, `likes`) VALUES 
(1, 3, '写得太好了，收藏了！', 12),
(1, 4, '感谢分享，学习了', 5),
(2, 3, '风神瞳收集真的很麻烦', 8),
(3, 2, '同意，我也觉得这个版本XX很强', 15),
(4, 2, '我平时玩原神和王者', 3),
(5, 3, '枫丹确实不错，值得玩', 7);

INSERT INTO `playmate_game_category` (`name`) VALUES ('王者荣耀'), ('原神'), ('绝地求生'), ('英雄联盟'), ('和平精英'), ('DOTA2'), ('CS2'), ('艾尔登法环'), ('我的世界'), ('星露谷物语');

INSERT INTO `playmate_rank_category` (`game_category_id`, `name`) VALUES 
(1, '青铜'), (1, '白银'), (1, '黄金'), (1, '铂金'), (1, '钻石'), (1, '星耀'), (1, '王者'),
(2, '冒险等级10以下'), (2, '冒险等级10-30'), (2, '冒险等级30-50'), (2, '冒险等级50以上'),
(3, '青铜'), (3, '白银'), (3, '黄金'), (3, '铂金'), (3, '钻石'), (3, '大师'), (3, '宗师'), (3, '战神'),
(4, '黑铁'), (4, '青铜'), (4, '白银'), (4, '黄金'), (4, '铂金'), (4, '钻石'), (4, '大师'), (4, '宗师'), (4, '王者'),
(5, '热血青铜'), (5, '不屈白银'), (5, '英勇黄金'), (5, '坚韧铂金'), (5, '不朽星钻'), (5, '荣耀皇冠'), (5, '超级王牌'), (5, '无敌战神'),
(6, '先锋'), (6, '卫士'), (6, '中军'), (6, '统帅'), (6, '传奇'), (6, '万古流芳'), (6, '超凡入圣'), (6, '冠绝一世'),
(7, '白银'), (7, '黄金'), (7, '白银精英'), (7, '黄金精英'), (7, '大师'), (7, '全球精英'), (7, '传奇大师'), (7, '无上之位'),
(8, '新手'), (8, '入门'), (8, '熟练'), (8, '精通'), (8, '专家'), (8, '大师'), (8, '传奇'),
(9, '新手'), (9, '学徒'), (9, '熟练工'), (9, '工匠'), (9, '大师'), (9, '传奇'),
(10, '新手农民'), (10, '农场学徒'), (10, '熟练农夫'), (10, '农场大师'), (10, '农业专家');

INSERT INTO `playmate_price_category` (`min_price`, `max_price`, `name`) VALUES 
(0, 50, '低价'), (50, 100, '中价'), (100, 200, '高价'), (200, 500, '豪华');

INSERT INTO `playmate` (`user_id`, `game_category_id`, `rank_category_id`, `price_category_id`, `price_per_hour`, `order_count`, `bio`) VALUES 
(5, 1, 7, 2, 100.00, 0, '王者荣耀王者段位，擅长打野位置，带飞不迷路'),
(2, 2, 11, 2, 120.00, 0, '原神50级冒险等级，熟悉各个地图探索，可帮做任务');

-- 更新用户表的is_playmate字段
UPDATE `user` SET `is_playmate` = 1 WHERE `id` IN (2, 5);