/*
MySQL Data Transfer
Source Host: localhost
Source Database: lowcarbon
Target Host: localhost
Target Database: lowcarbon
Date: 2025/9/9 9:31:32
*/

SET FOREIGN_KEY_CHECKS=0;
-- ----------------------------
-- Table structure for carbon_account
-- ----------------------------
CREATE TABLE `carbon_account` (
  `carbon_account_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  `total_carbon_emission` decimal(12,2) NOT NULL,
  `carbon_reduction` decimal(12,2) NOT NULL,
  `travel_id` int DEFAULT NULL,
  `home_action_id` int DEFAULT NULL,
  `last_update_time` datetime NOT NULL,
  `Orders_id` int DEFAULT NULL,
  PRIMARY KEY (`carbon_account_id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for goods
-- ----------------------------
CREATE TABLE `goods` (
  `goods_id` int NOT NULL AUTO_INCREMENT,
  `goods_name` varchar(100) NOT NULL,
  `goods_details` text,
  `carbon_price` decimal(10,2) DEFAULT NULL,
  `money_price` decimal(10,2) DEFAULT NULL,
  `goods_type` varchar(50) DEFAULT NULL,
  `goods_image` varchar(200) DEFAULT NULL,
  `goods_status` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `goods_stock` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`goods_id`)
) ENGINE=InnoDB AUTO_INCREMENT=215 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for home_record
-- ----------------------------
CREATE TABLE `home_record` (
  `home_action_id` int NOT NULL AUTO_INCREMENT,
  `home_action_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `home_action_quantity` decimal(8,2) NOT NULL,
  `home_earned_points` int unsigned NOT NULL,
  `home_date` date NOT NULL,
  `home_photo` varchar(255) NOT NULL,
  `home_time` time NOT NULL,
  `home_carbon_reduction` decimal(10,2) NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`home_action_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `manager` (
  `manager_name` varchar(10) DEFAULT NULL,
  `manager_password` varchar(10) DEFAULT NULL,
  `manager_id` int NOT NULL AUTO_INCREMENT,
  `manager_avatar` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`manager_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3;

-- ----------------------------
-- Table structure for medal
-- ----------------------------
CREATE TABLE `medal` (
  `medal_id` int NOT NULL,
  `medal_name` varchar(50) NOT NULL,
  `medal_rules` varchar(255) DEFAULT NULL,
  `medal_state` int DEFAULT NULL,
  `medal_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `medal_aborn` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for medal_user_info
-- ----------------------------
CREATE TABLE `medal_user_info` (
  `medal_user_info_id` int NOT NULL AUTO_INCREMENT,
  `medal_date` date NOT NULL,
  `user_id` int DEFAULT NULL,
  `medal_id` int DEFAULT NULL,
  PRIMARY KEY (`medal_user_info_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for orders
-- ----------------------------
CREATE TABLE `orders` (
  `orders_id` int NOT NULL AUTO_INCREMENT,
  `goods_id` int DEFAULT NULL,
  `gnee_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  `carbon_cost` decimal(10,2) DEFAULT NULL,
  `money_cost` decimal(10,2) DEFAULT NULL,
  `gnee_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `gnee_phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `orders_freight` varchar(20) DEFAULT NULL,
  `orders_ctime` date DEFAULT NULL,
  `orders_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`orders_id`)
) ENGINE=InnoDB AUTO_INCREMENT=774321324 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for travel_record
-- ----------------------------
CREATE TABLE `travel_record` (
  `travel_id` int NOT NULL AUTO_INCREMENT,
  `travel_mode` varchar(50) NOT NULL,
  `travel_date` date NOT NULL,
  `travel_time` time NOT NULL,
  `travel_distance` decimal(8,2) NOT NULL,
  `travel_photo` varchar(255) NOT NULL,
  `travel_start_point` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `travel_end_point` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `travel_remark` varchar(255) DEFAULT NULL,
  `travel_earned_points` int DEFAULT NULL,
  `travel_carbon_reduction` decimal(10,2) DEFAULT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`travel_id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for user_comments
-- ----------------------------
CREATE TABLE `user_comments` (
  `comment_id` int NOT NULL AUTO_INCREMENT COMMENT '评论唯一ID',
  `comment_user_id` int NOT NULL COMMENT '评论用户ID（关联users.user_id）',
  `be_commented_user_id` int NOT NULL COMMENT '被评论用户ID（关联users.user_id）',
  `be_commented_work_id` int NOT NULL COMMENT '被评论的作品id',
  `comment_content` varchar(255) NOT NULL COMMENT '评论内容',
  `comment_date` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评论日期',
  `comment_status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '评论状态：1=正常，0=审核中，-1=已删除',
  PRIMARY KEY (`comment_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for user_info
-- ----------------------------
CREATE TABLE `user_info` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `user_name` varchar(50) NOT NULL,
  `user_password` varchar(100) NOT NULL,
  `user_address` varchar(255) DEFAULT NULL,
  `user_phone` varchar(15) NOT NULL,
  `user_remark` varchar(100) DEFAULT NULL,
  `user_avatar` varchar(50) DEFAULT NULL,
  `user_register_time` datetime DEFAULT NULL,
  `user_status` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for user_like
-- ----------------------------
CREATE TABLE `user_like` (
  `like_id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `work_id` int NOT NULL,
  `like_time` date NOT NULL,
  PRIMARY KEY (`like_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for user_work
-- ----------------------------
CREATE TABLE `user_work` (
  `work_id` int NOT NULL AUTO_INCREMENT,
  `work_theme` varchar(255) DEFAULT NULL,
  `work_release_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `work_total_like` int unsigned DEFAULT '0',
  `work_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`work_id`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for user_work_like
-- ----------------------------
CREATE TABLE `user_work_like` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `work_id` int NOT NULL,
  `like_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `is_like` tinyint(1) DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_work` (`user_id`,`work_id`)
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for work_manager
-- ----------------------------
CREATE TABLE `work_manager` (
  `id` int NOT NULL AUTO_INCREMENT,
  `work_id` int NOT NULL,
  `manage_state` varchar(50) DEFAULT NULL,
  `manage_result` varchar(50) DEFAULT NULL,
  `manage_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `manage_reson` varchar(150) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records 
-- ----------------------------
INSERT INTO `goods` VALUES ('1', '水杯', '环保水杯', '2000.00', '14.97', '生活服务', 'https://cbu01.alicdn.com/img/ibank/O1CN014uxndZ1pxcKjEKi62_!!2214834085427-0-cib.jpg', '待上架', '38');
INSERT INTO `goods` VALUES ('2', '防晒帽', '防晒', '3000.00', '19.90', '生活服务', 'https://img.alicdn.com/bao/uploaded/O1CN01nv5O7V1MYJXy8yuuI_!!6000000001446-0-yinhe.jpg', '待上架', '200');
INSERT INTO `goods` VALUES ('3', '1元公交车优惠券', '1元公交车优惠券', '100.00', '1.00', '出行便利', '1yuan.png', '已下架', '300');
INSERT INTO `goods` VALUES ('4', '毛巾', '毛巾', '1000.00', '8.90', '生活服务', 'https://cbu01.alicdn.com/img/ibank/2017/993/268/7768862399_1224758167.jpg', '已上架', '230');
INSERT INTO `goods` VALUES ('5', '纸巾', '纸巾', '3000.00', '19.90', '生活服务', 'https://img.alicdn.com/i2/3067160409/O1CN01IbxiDI1EtMeztNNKx_!!3067160409.jpg', '已上架', '500');
INSERT INTO `goods` VALUES ('6', '环保拖鞋', '环保', '3000.00', '19.90', '生活服务', 'https://ts1.tc.mm.bing.net/th/id/OIP-C.V4Ln9alqlWU9eKZgOOo36QHaHa?rs=1&pid=ImgDetMain&o=7&rm=3', '已下架', '230');
INSERT INTO `goods` VALUES ('7', '2元公交车优惠券', '2元公交车优惠券', '200.00', '2.00', '出行便利', '2yuan.png', '已上架', '230');
INSERT INTO `goods` VALUES ('8', '3元公交车优惠券', '3元公交车优惠券', '300.00', '3.00', '出行便利', '3yuan.png', '已上架', '680');
INSERT INTO `goods` VALUES ('10', '5元公交车优惠券', '5元公交车优惠券', '500.00', '5.00', '出行便利', '5yuan.png', '已下架', '670');
INSERT INTO `goods` VALUES ('11', '7元公交车优惠券', '7元公交车优惠券', '700.00', '7.00', '出行便利', '7yuan.png', '已上架', '340');
INSERT INTO `goods` VALUES ('12', '10元公交车优惠券', '10元公交车优惠券', '1000.00', '10.00', '出行便利', '10yuan.png', '已上架', '440');
INSERT INTO `goods` VALUES ('13', '优酷视频会员周卡', '优酷视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'you7.png', '已下架', '560');
INSERT INTO `goods` VALUES ('14', '优酷视频会员月卡', '优酷视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'you30.png', '已上架', '680');
INSERT INTO `goods` VALUES ('15', '爱奇艺视频会员周卡', '爱奇艺视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'aiqiyi7.png', '已下架', '340');
INSERT INTO `goods` VALUES ('16', '爱奇艺视频会员月卡', '爱奇艺视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'aiqiyi30.png', '已上架', '30');
INSERT INTO `goods` VALUES ('17', '腾讯视频会员周卡', '腾讯视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'teng7.png', '已上架', '400');
INSERT INTO `goods` VALUES ('18', '腾讯视频会员月卡', '腾讯视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'teng30.png', '已上架', '230');
INSERT INTO `goods` VALUES ('19', '哔哩哔哩会员周卡', '哔哩哔哩会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'bili7.png', '已下架', '230');
INSERT INTO `goods` VALUES ('20', '哔哩哔哩会员月卡', '哔哩哔哩会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'bili30.png', '已上架', '0');
INSERT INTO `goods` VALUES ('21', '芒果会员周卡', '芒果视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'mang7.png', '已上架', '0');
INSERT INTO `goods` VALUES ('22', '芒果会员月卡', '芒果视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'mang30.png', '已下架', '0');
INSERT INTO `goods` VALUES ('23', '跳绳', '跳绳', '500.00', '5.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/2016/737/744/2793447737_944443003.jpg', '已下架', '460');
INSERT INTO `goods` VALUES ('24', '瑜伽垫', '瑜伽垫', '1100.00', '11.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/TB1ZVALc5cKOu4jSZKbSuw19XXa.jpg', '已上架', '23');
INSERT INTO `goods` VALUES ('25', '拉力器', '拉力器', '1300.00', '12.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/O1CN018B2z6Y1DmfQi3Woa5_!!2213287560259-0-cib.jpg?__r__=1686211105166', '已下架', '556');
INSERT INTO `goods` VALUES ('26', '呼啦圈', '呼啦圈', '700.00', '7.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/i4/2455164953/O1CN018FI3xl1mSWU0UClAP_!!0-item_pic.jpg', '已上架', '896');
INSERT INTO `goods` VALUES ('27', '按摩捶', '按摩捶', '800.00', '8.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/O1CN014MGNMi245lqWq9Pdb_!!1714737340-0-cib.jpg', '已下架', '345');
INSERT INTO `goods` VALUES ('28', '健身哑铃', '健身哑铃', '2000.00', '19.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/i4/751752153/O1CN01ibCR6G1Rm7XEOdj5E_!!0-item_pic.jpg', '已上架', '348');


INSERT INTO `medal` VALUES ('1', '骑行达人', '骑行三次', '1', 'app.media.medal2_1', '0');
INSERT INTO `medal` VALUES ('2', '公交达人', '乘坐公交车三次', '1', 'app.media.medal10_1', '0');
INSERT INTO `medal` VALUES ('3', '步行达人', '步行三次', '1', 'app.media.medal12_1', '0');
INSERT INTO `medal` VALUES ('1', '骑行达人', '骑行三次', '0', 'app.media.medal2', '0');
INSERT INTO `medal` VALUES ('2', '公交达人', '乘坐公交车三次', '0', 'app.media.medal10', '0');
INSERT INTO `medal` VALUES ('3', '步行达人', '步行三次', '0', 'app.media.medal12', '0');
INSERT INTO `medal` VALUES ('4', '地铁达人', '乘坐地铁三次', '0', 'app.media.medal11', '0');
INSERT INTO `medal` VALUES ('4', '地铁达人', '乘坐地铁三次', '1', 'app.media.medal11_1', '0');
INSERT INTO `medal` VALUES ('5', '拼车达人', '与人拼车三次', '0', 'app.media.medal13', '0');
INSERT INTO `medal` VALUES ('5', '拼车达人', '与人拼车三次', '1', 'app.media.medal13_1', '0');
INSERT INTO `medal` VALUES ('6', '衣物回收达人', '衣物回收三次', '0', 'app.media.medal14', '0');
INSERT INTO `medal` VALUES ('6', '衣物回收达人', '衣物回收三次', '1', 'app.media.medal14_1', '0');
INSERT INTO `medal` VALUES ('7', '节电达人', '节电三次', '0', 'app.media.medal1', '0');
INSERT INTO `medal` VALUES ('7', '节电达人', '节电三次', '1', 'app.media.medal1_1', '0');
INSERT INTO `medal` VALUES ('8', '节水达人', '节水三次', '0', 'app.media.medal6', '0');
INSERT INTO `medal` VALUES ('8', '节水达人', '节水三次', '1', 'app.media.medal6_1', '1');