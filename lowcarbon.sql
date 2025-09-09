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
  PRIMARY KEY (`goods_id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for home_record
-- ----------------------------
CREATE TABLE `home_record` (
  `home_action_id` int NOT NULL AUTO_INCREMENT,
  `home_action_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `home_action_quantity` decimal(8,2) NOT NULL,
  `home_earned_points` int unsigned NOT NULL,
  `home_date` date NOT NULL,
  `home_time` time NOT NULL,
  `home_carbon_reduction` decimal(10,2) NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`home_action_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
  `gnee_name` varchar(50) NOT NULL,
  `gnee_phone` varchar(15) NOT NULL,
  PRIMARY KEY (`orders_id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for travel_record
-- ----------------------------
CREATE TABLE `travel_record` (
  `travel_id` int NOT NULL AUTO_INCREMENT,
  `travel_mode` varchar(50) NOT NULL,
  `travel_date` date NOT NULL,
  `travel_time` time NOT NULL,
  `travel_distance` decimal(8,2) NOT NULL,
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
  `user_avatar` varchar(50) DEFAULT NULL,
  `user_status` varchar(20) DEFAULT '正常',
  `user_remark` varchar(20) DEFAULT '正常',
  `user_register_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=57 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
INSERT INTO `carbon_account` VALUES ('1', '1', '1170.00', '770.00', '1', '1', '2025-08-19 15:40:07', '1');
INSERT INTO `carbon_account` VALUES ('2', '2', '1000.00', '444.00', null, null, '2025-08-21 15:13:11', null);
INSERT INTO `carbon_account` VALUES ('3', '3', '2000.00', '1000.00', '0', '0', '2025-08-21 15:13:46', '0');
INSERT INTO `carbon_account` VALUES ('7', '10', '0.00', '0.00', '0', '0', '2025-08-22 10:07:16', '0');
INSERT INTO `carbon_account` VALUES ('8', '19', '56.00', '56.00', '0', '0', '2025-08-25 15:34:41', '0');
INSERT INTO `goods` VALUES ('1', '水杯', '环保水杯', '2000.00', '14.50', '生活服务', 'https://cbu01.alicdn.com/img/ibank/O1CN014uxndZ1pxcKjEKi62_!!2214834085427-0-cib.jpg');
INSERT INTO `goods` VALUES ('2', '防晒帽', '防晒', '3000.00', '19.90', '生活服务', 'https://img.alicdn.com/bao/uploaded/O1CN01nv5O7V1MYJXy8yuuI_!!6000000001446-0-yinhe.jpg');
INSERT INTO `goods` VALUES ('3', '1元公交车优惠券', '1元公交车优惠券', '100.00', '1.00', '出行便利', '1yuan.png');
INSERT INTO `goods` VALUES ('4', '毛巾', '毛巾', '1000.00', '8.90', '生活服务', 'https://cbu01.alicdn.com/img/ibank/2017/993/268/7768862399_1224758167.jpg');
INSERT INTO `goods` VALUES ('5', '纸巾', '纸巾', '3000.00', '19.90', '生活服务', 'https://img.alicdn.com/i2/3067160409/O1CN01IbxiDI1EtMeztNNKx_!!3067160409.jpg');
INSERT INTO `goods` VALUES ('6', '环保拖鞋', '环保', '3000.00', '19.90', '生活服务', 'https://ts1.tc.mm.bing.net/th/id/OIP-C.V4Ln9alqlWU9eKZgOOo36QHaHa?rs=1&pid=ImgDetMain&o=7&rm=3');
INSERT INTO `goods` VALUES ('7', '2元公交车优惠券', '2元公交车优惠券', '200.00', '2.00', '出行便利', '2yuan.png');
INSERT INTO `goods` VALUES ('8', '3元公交车优惠券', '3元公交车优惠券', '300.00', '3.00', '出行便利', '3yuan.png');
INSERT INTO `goods` VALUES ('10', '5元公交车优惠券', '5元公交车优惠券', '500.00', '5.00', '出行便利', '5yuan.png');
INSERT INTO `goods` VALUES ('11', '7元公交车优惠券', '7元公交车优惠券', '700.00', '7.00', '出行便利', '7yuan.png');
INSERT INTO `goods` VALUES ('12', '10元公交车优惠券', '10元公交车优惠券', '1000.00', '10.00', '出行便利', '10yuan.png');
INSERT INTO `goods` VALUES ('13', '优酷视频会员周卡', '优酷视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'you7.png');
INSERT INTO `goods` VALUES ('14', '优酷视频会员月卡', '优酷视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'you30.png');
INSERT INTO `goods` VALUES ('15', '爱奇艺视频会员周卡', '爱奇艺视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'aiqiyi7.png');
INSERT INTO `goods` VALUES ('16', '爱奇艺视频会员月卡', '爱奇艺视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'aiqiyi30.png');
INSERT INTO `goods` VALUES ('17', '腾讯视频会员周卡', '腾讯视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'teng7.png');
INSERT INTO `goods` VALUES ('18', '腾讯视频会员月卡', '腾讯视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'teng30.png');
INSERT INTO `goods` VALUES ('19', '哔哩哔哩会员周卡', '哔哩哔哩会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'bili7.png');
INSERT INTO `goods` VALUES ('20', '哔哩哔哩会员月卡', '哔哩哔哩会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'bili30.png');
INSERT INTO `goods` VALUES ('21', '芒果会员周卡', '芒果视频会员周卡，七天VIP，购买后将充值到该账户手机号上', '700.00', '4.90', '影视娱乐', 'mang7.png');
INSERT INTO `goods` VALUES ('22', '芒果会员月卡', '芒果视频会员月卡，31天VIP，购买后将充值到该账户手机号上', '3000.00', '19.90', '影视娱乐', 'mang30.png');
INSERT INTO `goods` VALUES ('23', '跳绳', '跳绳', '500.00', '5.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/2016/737/744/2793447737_944443003.jpg');
INSERT INTO `goods` VALUES ('24', '瑜伽垫', '瑜伽垫', '1100.00', '11.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/TB1ZVALc5cKOu4jSZKbSuw19XXa.jpg');
INSERT INTO `goods` VALUES ('25', '拉力器', '拉力器', '1300.00', '12.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/O1CN018B2z6Y1DmfQi3Woa5_!!2213287560259-0-cib.jpg?__r__=1686211105166');
INSERT INTO `goods` VALUES ('26', '呼啦圈', '呼啦圈', '700.00', '7.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/i4/2455164953/O1CN018FI3xl1mSWU0UClAP_!!0-item_pic.jpg');
INSERT INTO `goods` VALUES ('27', '按摩捶', '按摩捶', '800.00', '8.90', '运动健康', 'https://cbu01.alicdn.com/img/ibank/O1CN014MGNMi245lqWq9Pdb_!!1714737340-0-cib.jpg');
INSERT INTO `goods` VALUES ('28', '健身哑铃', '健身哑铃', '2000.00', '19.90', '运动健康', 'https://img.alicdn.com/bao/uploaded/i4/751752153/O1CN01ibCR6G1Rm7XEOdj5E_!!0-item_pic.jpg');
INSERT INTO `home_record` VALUES ('1', '节水', '111.00', '222', '2025-08-21', '10:28:51', '11100.00', '1');
INSERT INTO `home_record` VALUES ('2', '节水', '50.00', '100', '2025-08-21', '15:15:56', '5000.00', '1');
INSERT INTO `home_record` VALUES ('3', '节电', '1000.00', '2000', '2025-08-21', '15:21:48', '100000.00', '3');
INSERT INTO `home_record` VALUES ('4', '节电', '10.00', '20', '2025-08-23', '14:37:07', '1000.00', '1');
INSERT INTO `home_record` VALUES ('5', '节水', '10.00', '20', '2025-08-23', '14:41:42', '1000.00', '1');
INSERT INTO `home_record` VALUES ('6', '节电', '120.00', '240', '2025-08-23', '15:12:32', '12000.00', '1');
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
INSERT INTO `medal_user_info` VALUES ('1', '2025-08-15', '1', '1');
INSERT INTO `medal_user_info` VALUES ('2', '2025-08-15', '1', '2');
INSERT INTO `medal_user_info` VALUES ('3', '2025-08-23', '1', '8');
INSERT INTO `orders` VALUES ('2', '14', '1111', '1', '3000.00', '19.90', 'aaaaa', '15632462598');
INSERT INTO `orders` VALUES ('3', '1', '11111', '1', '2000.00', '14.50', '111', '15262536498');
INSERT INTO `orders` VALUES ('4', '1', '11111', '1', '2000.00', '0.00', 'nian', '16325965852');
INSERT INTO `orders` VALUES ('5', '4', '111', '3', '1000.00', '0.00', '111', '16958265236');
INSERT INTO `orders` VALUES ('6', '3', '1', '1', '100.00', '0.00', '1', '12345678956');
INSERT INTO `orders` VALUES ('7', '1', 'Briton', '19', '0.00', '14.50', 'Him', '15345678912');
INSERT INTO `orders` VALUES ('8', '8', '1111', '1', '300.00', '0.00', 'Norton', '12345678956');
INSERT INTO `travel_record` VALUES ('1', '公交', '2025-08-21', '15:02:03', '12.00', 'ziyundongyuan ', 'shuxundalou', 'wu', '24', '480.00', '1');
INSERT INTO `travel_record` VALUES ('2', '地铁', '2025-08-21', '15:10:15', '20.00', '1', '2', '', '40', '800.00', '1');
INSERT INTO `travel_record` VALUES ('3', '公交', '2025-08-21', '15:16:57', '12.00', '1', '1', '', '24', '480.00', '1');
INSERT INTO `travel_record` VALUES ('4', '公交', '2025-08-22', '17:40:14', '10.00', '', '', '', '20', '400.00', '1');
INSERT INTO `travel_record` VALUES ('5', '公交', '2025-08-23', '11:01:19', '15.00', '1', '2', '', '30', '600.00', '1');
INSERT INTO `travel_record` VALUES ('6', '公交', '2025-08-23', '15:12:24', '12.00', '', '', '', '24', '480.00', '1');
INSERT INTO `travel_record` VALUES ('7', '公交', '2025-08-23', '15:22:56', '5.00', '', '', '', '10', '200.00', '1');
INSERT INTO `travel_record` VALUES ('8', '公交', '2025-08-23', '15:23:10', '2.00', '', '', '', '4', '80.00', '1');
INSERT INTO `travel_record` VALUES ('9', '公交', '2025-08-23', '15:23:35', '2.00', '', '', '', '4', '80.00', '1');
INSERT INTO `travel_record` VALUES ('10', '步行', '2025-08-25', '15:40:30', '2.00', '', '', 'good day', '16', '320.00', '19');
INSERT INTO `travel_record` VALUES ('11', '自行车', '2025-08-25', '16:12:44', '5.00', '', '', 'wind!!!!!!!!!!!!!!!', '40', '800.00', '19');
INSERT INTO `travel_record` VALUES ('12', '步行', '2025-08-25', '16:55:20', '1.00', '', '', 'goodgood', '8', '160.00', '1');
INSERT INTO `user_info` VALUES ('1', 'Norton', '123456', '英国', '17345678956', 'app.media.tou8', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('2', 'Nibe', '123456', '河北', '15642369856', 'app.media.tou4', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('3', 'Jenny', '123456', '秦皇岛', '15642689756', 'app.media.tou5', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('4', '小明', '123456', null, '12352634859', 'app.media.tou4', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('5', '小红', '123456', null, '15263485963', 'app.media.tou1', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('10', 'Marry', '', null, '15682365985', 'app.media.tou2', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('11', 'Jenny', '123456', null, '15682365984', 'app.media.tou7', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('12', 'Danny', '123456', null, '18563529654', 'app.media.tou10', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('13', 'Tom', '123456', null, '18563529657', 'app.media.tou11', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('14', 'xaioming', '123456', null, '15362456895', 'app.media.tou9', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('16', 'xmx', '', null, '18563259645', 'app.media.tou13', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('19', 'Him', '123456', null, '15345678912', 'app.media.head6', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('23', '小草', '', '3333333333', '16352987456', '55667788', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('25', '小花花', '', null, '16523698567', '55667788', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('26', 'grood', '', null, '16589657234', '22222222', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('28', 'aaa', '123456', null, '16589657235', '11111111', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('29', 'bbb', '123456', null, '16589657236', '222222', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('30', 'ccc', '123456', null, '16589657237', '333333', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('31', 'ddd', '123456', null, '16589657238', '4444444', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('32', 'eee', '123456', null, '16589657239', '555555', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('33', 'fff', '123456', null, '16589657221', '666666', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('34', 'ggg', '123456', null, '16589657222', '777777', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('36', 'iii', '123456', null, '16589657224', '9999999', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('38', 'kkk', '123456', null, '16589657226', '000111', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('40', 'mmm', '123456', null, '16589657228', '000333', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('41', 'nnn', '123456', null, '16589657229', '000444', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('42', 'ooo', '123456', null, '16589657231', '000555', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('43', 'ppp', '123456', null, '16589657232', '000666', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('44', 'qqq', '123456', null, '16589657233', '000777', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('45', 'rrr', '123456', null, '16589657234', '000888', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('46', 'sss', '123456', null, '16589657235', '000999', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('47', 'ttt', '123456', null, '16589657236', '111222', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('49', 'vvv', '', null, '16589657693', '111444', '正常', '正常', '2025-09-06 10:27:52');
INSERT INTO `user_info` VALUES ('53', 'zzz', '123456', null, '16589657242', '111888', '禁用', '', '2025-09-06 10:27:52');
INSERT INTO `user_work` VALUES ('2', '绿色', '2025-08-16 11:14:47', '6', 'app.media.work2', '3');
INSERT INTO `user_work` VALUES ('3', '一棵高大的树', '2025-08-16 00:00:00', '10', 'app.media.work3', '3');
INSERT INTO `user_work` VALUES ('4', '鼠鼠我呀', '2025-08-18 00:00:00', '5', 'app.media.work4', '2');
INSERT INTO `user_work` VALUES ('5', '叫我丧彪', '2025-08-18 00:00:00', '3', 'app.media.work5', '4');
INSERT INTO `user_work` VALUES ('6', '我俩天下第一坠坠好', '2025-08-19 00:00:00', '1', 'app.media.work6', '1');
INSERT INTO `user_work` VALUES ('7', '今天坐公交', '2025-08-19 00:00:00', '1', 'app.media.work7', '5');
INSERT INTO `user_work` VALUES ('10', '树的树缝', '2025-08-19 00:00:00', '1', 'app.media.work8', '2');
INSERT INTO `user_work` VALUES ('14', 'road', '2025-08-19 00:00:00', '0', 'app.media.tree4', '10');
INSERT INTO `user_work` VALUES ('15', 'catcatgoodgood', '2025-08-19 00:00:00', '0', 'app.media.work5', '11');
INSERT INTO `user_work` VALUES ('17', 'yitiaoxiaolu6666', '2025-08-21 00:00:00', '3', 'app.media.tree4', '5');
INSERT INTO `user_work` VALUES ('18', '我嘟嘟逼人？', '2025-08-21 00:00:00', '3', 'app.media.work5', '12');
INSERT INTO `user_work` VALUES ('19', '我吗', '2025-08-21 00:00:00', '1', 'app.media.work4', '14');
INSERT INTO `user_work` VALUES ('20', '是小茂密啊啊', '2025-08-21 00:00:00', '2', 'app.media.work5', '13');
INSERT INTO `user_work` VALUES ('21', '等枝桠', '2025-08-21 00:00:00', '1', 'app.media.tree2', '12');
INSERT INTO `user_work` VALUES ('22', 'oioi', '2025-08-21 00:00:00', '0', 'app.media.work4', '1');
INSERT INTO `user_work` VALUES ('24', 'meimeisangnei', '2025-08-23 00:00:00', '9', 'app.media.work6', '1');
INSERT INTO `user_work` VALUES ('25', 'cute cat', '2025-08-25 00:00:00', '0', 'app.media.work5', '19');
INSERT INTO `user_work_like` VALUES ('2', '3', '2', '2025-08-23 17:00:49', '1');
INSERT INTO `user_work_like` VALUES ('4', '2', '4', '2025-08-23 17:01:07', '1');
INSERT INTO `user_work_like` VALUES ('5', '4', '6', '2025-08-23 17:01:20', '1');
INSERT INTO `user_work_like` VALUES ('19', '1', '20', '2025-08-25 14:48:54', '1');
INSERT INTO `user_work_like` VALUES ('24', '1', '10', '2025-08-25 14:55:29', '1');
INSERT INTO `user_work_like` VALUES ('35', '1', '18', '2025-08-25 15:12:45', '1');
INSERT INTO `user_work_like` VALUES ('38', '1', '24', '2025-08-25 15:22:47', '1');
INSERT INTO `user_work_like` VALUES ('39', '19', '24', '2025-08-25 15:36:15', '1');
INSERT INTO `user_work_like` VALUES ('40', '1', '19', '2025-08-25 16:55:46', '1');
INSERT INTO `work_manager` VALUES ('1', '2', '已审核', '通过', '2025-09-05 15:28:45', null);
INSERT INTO `work_manager` VALUES ('2', '3', '已审核', '通过', '2025-09-05 15:28:45', null);
INSERT INTO `work_manager` VALUES ('3', '4', '已审核', '通过', '2025-09-05 15:29:41', null);
INSERT INTO `work_manager` VALUES ('4', '5', '已审核', '驳回', '2025-09-05 15:29:58', '暴力血腥与恐怖');
INSERT INTO `work_manager` VALUES ('5', '6', '已审核', '通过', '2025-09-05 00:00:00', '侵犯隐私与人身攻击');
INSERT INTO `work_manager` VALUES ('6', '7', '已审核', '驳回', '2025-09-05 00:00:00', '侵犯隐私与人身攻击');
INSERT INTO `work_manager` VALUES ('7', '10', '未审核', null, '2025-09-05 15:30:44', null);
INSERT INTO `work_manager` VALUES ('8', '14', '未审核', null, '2025-09-05 15:30:55', null);
INSERT INTO `work_manager` VALUES ('9', '15', '已审核', '通过', '2025-09-05 16:28:22', null);
INSERT INTO `work_manager` VALUES ('10', '17', '已审核', '驳回', '2025-09-05 16:28:35', '垃圾广告与营销');
INSERT INTO `work_manager` VALUES ('11', '18', '已审核', '通过', '2025-09-05 16:28:51', null);
INSERT INTO `work_manager` VALUES ('12', '19', '已审核', '通过', '2025-09-05 16:29:10', null);
INSERT INTO `work_manager` VALUES ('13', '20', '已审核', '通过', '2025-09-05 00:00:00', '垃圾广告与营销');
INSERT INTO `work_manager` VALUES ('14', '21', '已审核', '驳回', '2025-09-05 00:00:00', '虚假与诈骗信息');
INSERT INTO `work_manager` VALUES ('15', '22', '已审核', '通过', '2025-09-08 00:00:00', null);
INSERT INTO `work_manager` VALUES ('16', '24', '已审核', '通过', '2025-09-05 00:00:00', null);
INSERT INTO `work_manager` VALUES ('17', '25', '已审核', '通过', '2025-09-05 00:00:00', '虚假与诈骗信息');
