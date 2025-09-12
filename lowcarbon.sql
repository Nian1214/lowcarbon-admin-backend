/*
MySQL Data Transfer
Source Host: localhost
Source Database: lowcarbon
Target Host: localhost
Target Database: lowcarbon
Date: 2025/9/12 16:38:04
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
) ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
  `home_time` time NOT NULL,
  `home_carbon_reduction` decimal(10,2) NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`home_action_id`)
) ENGINE=InnoDB AUTO_INCREMENT=152 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Table structure for manager
-- ----------------------------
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
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=777342355 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=86 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=126 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=57 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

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
) ENGINE=InnoDB AUTO_INCREMENT=38 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- ----------------------------
-- Records 
-- ----------------------------
INSERT INTO `carbon_account` VALUES ('9', '21', '406510.00', '389210.00', '0', '0', '2025-09-09 14:30:14', '0');
INSERT INTO `carbon_account` VALUES ('10', '22', '8860.00', '5860.00', '0', '0', '2025-09-10 14:54:27', '0');
INSERT INTO `carbon_account` VALUES ('11', '23', '4347.00', '2347.00', '0', '0', '2025-09-08 15:00:18', '0');
INSERT INTO `carbon_account` VALUES ('12', '24', '222.00', '222.00', '0', '0', '2025-09-10 15:29:21', '0');
INSERT INTO `carbon_account` VALUES ('13', '25', '86.00', '86.00', '0', '0', '2025-09-11 14:47:39', '0');
INSERT INTO `carbon_account` VALUES ('14', '1', '18678.00', '17678.00', '0', '0', '2025-01-11 17:07:54', '0');
INSERT INTO `carbon_account` VALUES ('15', '26', '0.00', '0.00', '0', '0', '2024-09-15 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('16', '27', '0.00', '0.00', '0', '0', '2024-09-22 14:15:00', '0');
INSERT INTO `carbon_account` VALUES ('17', '28', '0.00', '0.00', '0', '0', '2024-10-05 10:45:00', '0');
INSERT INTO `carbon_account` VALUES ('18', '29', '0.00', '0.00', '0', '0', '2024-10-18 16:20:00', '0');
INSERT INTO `carbon_account` VALUES ('19', '30', '0.00', '0.00', '0', '0', '2024-11-02 09:10:00', '0');
INSERT INTO `carbon_account` VALUES ('20', '31', '0.00', '0.00', '0', '0', '2024-11-15 15:30:00', '0');
INSERT INTO `carbon_account` VALUES ('21', '32', '0.00', '0.00', '0', '0', '2024-11-28 11:50:00', '0');
INSERT INTO `carbon_account` VALUES ('22', '33', '0.00', '0.00', '0', '0', '2024-12-10 17:25:00', '0');
INSERT INTO `carbon_account` VALUES ('23', '34', '0.00', '0.00', '0', '0', '2024-12-23 08:40:00', '0');
INSERT INTO `carbon_account` VALUES ('24', '35', '0.00', '0.00', '0', '0', '2025-01-05 14:10:00', '0');
INSERT INTO `carbon_account` VALUES ('25', '36', '0.00', '0.00', '0', '0', '2025-01-18 10:30:00', '0');
INSERT INTO `carbon_account` VALUES ('26', '37', '0.00', '0.00', '0', '0', '2025-01-30 16:45:00', '0');
INSERT INTO `carbon_account` VALUES ('27', '38', '0.00', '0.00', '0', '0', '2025-02-12 09:50:00', '0');
INSERT INTO `carbon_account` VALUES ('28', '39', '0.00', '0.00', '0', '0', '2025-02-25 15:20:00', '0');
INSERT INTO `carbon_account` VALUES ('29', '40', '0.00', '0.00', '0', '0', '2025-03-10 11:40:00', '0');
INSERT INTO `carbon_account` VALUES ('30', '41', '0.00', '0.00', '0', '0', '2025-03-22 17:10:00', '0');
INSERT INTO `carbon_account` VALUES ('31', '42', '0.00', '0.00', '0', '0', '2025-04-05 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('32', '43', '0.00', '0.00', '0', '0', '2025-04-18 14:50:00', '0');
INSERT INTO `carbon_account` VALUES ('33', '44', '0.00', '0.00', '0', '0', '2025-04-30 10:20:00', '0');
INSERT INTO `carbon_account` VALUES ('34', '45', '0.00', '0.00', '0', '0', '2025-05-12 16:40:00', '0');
INSERT INTO `carbon_account` VALUES ('35', '46', '0.00', '0.00', '0', '0', '2025-05-25 09:10:00', '0');
INSERT INTO `carbon_account` VALUES ('36', '47', '0.00', '0.00', '0', '0', '2025-06-07 15:30:00', '0');
INSERT INTO `carbon_account` VALUES ('37', '48', '0.00', '0.00', '0', '0', '2025-06-20 11:50:00', '0');
INSERT INTO `carbon_account` VALUES ('38', '49', '0.00', '0.00', '0', '0', '2025-07-03 17:20:00', '0');
INSERT INTO `carbon_account` VALUES ('39', '50', '0.00', '0.00', '0', '0', '2025-07-16 08:40:00', '0');
INSERT INTO `carbon_account` VALUES ('40', '51', '0.00', '0.00', '0', '0', '2025-07-29 14:10:00', '0');
INSERT INTO `carbon_account` VALUES ('41', '52', '0.00', '0.00', '0', '0', '2025-08-10 10:30:00', '0');
INSERT INTO `carbon_account` VALUES ('42', '53', '0.00', '0.00', '0', '0', '2025-08-23 16:50:00', '0');
INSERT INTO `carbon_account` VALUES ('43', '54', '0.00', '0.00', '0', '0', '2025-09-05 09:20:00', '0');
INSERT INTO `carbon_account` VALUES ('44', '55', '0.00', '0.00', '0', '0', '2025-09-11 11:30:00', '0');
INSERT INTO `carbon_account` VALUES ('45', '56', '0.00', '0.00', '0', '0', '2024-09-03 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('46', '57', '0.00', '0.00', '0', '0', '2024-09-10 08:20:00', '0');
INSERT INTO `carbon_account` VALUES ('47', '58', '0.00', '0.00', '0', '0', '2024-09-17 14:35:00', '0');
INSERT INTO `carbon_account` VALUES ('48', '59', '0.00', '0.00', '0', '0', '2024-09-24 10:50:00', '0');
INSERT INTO `carbon_account` VALUES ('49', '60', '0.00', '0.00', '0', '0', '2024-10-01 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('50', '61', '0.00', '0.00', '0', '0', '2024-10-08 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('51', '62', '0.00', '0.00', '0', '0', '2024-10-15 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('52', '63', '0.00', '0.00', '0', '0', '2024-10-22 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('53', '64', '0.00', '0.00', '0', '0', '2024-10-29 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('54', '65', '0.00', '0.00', '0', '0', '2024-11-05 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('55', '66', '0.00', '0.00', '0', '0', '2024-11-12 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('56', '67', '0.00', '0.00', '0', '0', '2024-11-19 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('57', '68', '0.00', '0.00', '0', '0', '2024-11-26 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('58', '69', '0.00', '0.00', '0', '0', '2024-12-03 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('59', '70', '0.00', '0.00', '0', '0', '2024-12-10 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('60', '71', '0.00', '0.00', '0', '0', '2024-12-17 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('61', '72', '0.00', '0.00', '0', '0', '2024-12-24 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('62', '73', '0.00', '0.00', '0', '0', '2025-01-07 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('63', '74', '0.00', '0.00', '0', '0', '2025-01-14 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('64', '75', '0.00', '0.00', '0', '0', '2025-01-21 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('65', '76', '0.00', '0.00', '0', '0', '2025-01-28 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('66', '77', '0.00', '0.00', '0', '0', '2025-02-04 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('67', '78', '0.00', '0.00', '0', '0', '2025-02-11 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('68', '79', '0.00', '0.00', '0', '0', '2025-02-18 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('69', '80', '0.00', '0.00', '0', '0', '2025-02-25 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('70', '81', '0.00', '0.00', '0', '0', '2025-03-04 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('71', '82', '0.00', '0.00', '0', '0', '2025-03-11 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('72', '83', '0.00', '0.00', '0', '0', '2025-03-18 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('73', '84', '0.00', '0.00', '0', '0', '2025-03-25 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('74', '85', '0.00', '0.00', '0', '0', '2025-04-01 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('75', '86', '0.00', '0.00', '0', '0', '2025-04-08 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('76', '87', '0.00', '0.00', '0', '0', '2025-04-15 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('77', '88', '0.00', '0.00', '0', '0', '2025-04-22 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('78', '89', '0.00', '0.00', '0', '0', '2025-04-29 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('79', '90', '0.00', '0.00', '0', '0', '2025-05-06 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('80', '91', '0.00', '0.00', '0', '0', '2025-05-13 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('81', '92', '0.00', '0.00', '0', '0', '2025-05-20 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('82', '93', '0.00', '0.00', '0', '0', '2025-05-27 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('83', '94', '0.00', '0.00', '0', '0', '2025-06-03 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('84', '95', '0.00', '0.00', '0', '0', '2025-06-10 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('85', '96', '0.00', '0.00', '0', '0', '2025-06-17 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('86', '97', '0.00', '0.00', '0', '0', '2025-06-24 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('87', '98', '0.00', '0.00', '0', '0', '2025-07-01 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('88', '99', '0.00', '0.00', '0', '0', '2025-07-08 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('89', '100', '0.00', '0.00', '0', '0', '2025-07-15 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('90', '101', '0.00', '0.00', '0', '0', '2025-07-22 09:30:00', '0');
INSERT INTO `carbon_account` VALUES ('91', '102', '0.00', '0.00', '0', '0', '2025-07-29 15:45:00', '0');
INSERT INTO `carbon_account` VALUES ('92', '103', '0.00', '0.00', '0', '0', '2025-08-05 11:00:00', '0');
INSERT INTO `carbon_account` VALUES ('93', '104', '0.00', '0.00', '0', '0', '2025-08-12 17:15:00', '0');
INSERT INTO `carbon_account` VALUES ('94', '105', '0.00', '0.00', '0', '0', '2025-08-19 08:30:00', '0');
INSERT INTO `carbon_account` VALUES ('95', '106', '0.00', '0.00', '0', '0', '2025-08-26 14:45:00', '0');
INSERT INTO `carbon_account` VALUES ('96', '107', '0.00', '0.00', '0', '0', '2025-09-02 10:00:00', '0');
INSERT INTO `carbon_account` VALUES ('97', '108', '0.00', '0.00', '0', '0', '2025-09-09 16:15:00', '0');
INSERT INTO `carbon_account` VALUES ('98', '109', '1427416.00', '1427416.00', '0', '0', '2024-09-07 09:30:00', '0');
INSERT INTO `goods` VALUES ('1', '水杯', '环保水杯', '2000.00', '14.97', '生活服务', 'https://cbu01.alicdn.com/img/ibank/O1CN014uxndZ1pxcKjEKi62_!!2214834085427-0-cib.jpg', '待上架', '38');
INSERT INTO `goods` VALUES ('2', '防晒帽', '防晒', '3000.00', '19.90', '生活服务', 'https://img.alicdn.com/bao/uploaded/O1CN01nv5O7V1MYJXy8yuuI_!!6000000001446-0-yinhe.jpg', '待上架', '200');
INSERT INTO `goods` VALUES ('3', '1元公交车优惠券', '1元公交车优惠券', '100.00', '1.00', '出行便利', '1yuan.png', '已下架', '300');
INSERT INTO `goods` VALUES ('4', '毛巾', '毛巾', '1000.00', '8.90', '生活服务', 'https://cbu01.alicdn.com/img/ibank/2017/993/268/7768862399_1224758167.jpg', '已上架', '229');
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
INSERT INTO `home_record` VALUES ('23', '节水', '2.00', '10', '2025-09-10', '17:51:55', '200.00', '21');
INSERT INTO `home_record` VALUES ('24', '节水', '1.00', '20', '2025-09-10', '17:51:57', '400.00', '21');
INSERT INTO `home_record` VALUES ('25', '节水', '3.00', '0', '2025-09-10', '17:52:00', '0.00', '21');
INSERT INTO `home_record` VALUES ('26', '节电', '50.00', '380', '2025-09-10', '17:52:05', '19000.00', '21');
INSERT INTO `home_record` VALUES ('27', '节电', '40.00', '480', '2025-09-10', '17:52:08', '24000.00', '21');
INSERT INTO `home_record` VALUES ('28', '节电', '60.00', '280', '2025-09-10', '17:52:09', '14000.00', '21');
INSERT INTO `home_record` VALUES ('29', '节水', '2.00', '10', '2025-09-10', '17:53:16', '200.00', '22');
INSERT INTO `home_record` VALUES ('30', '衣物回收', '4.00', '720', '2025-09-10', '17:53:30', '14400.00', '22');
INSERT INTO `home_record` VALUES ('31', '节电', '70.00', '180', '2025-09-10', '17:53:42', '9000.00', '22');
INSERT INTO `home_record` VALUES ('32', '节电', '90.00', '0', '2025-09-10', '17:53:44', '0.00', '22');
INSERT INTO `home_record` VALUES ('33', '衣物回收', '8.00', '1440', '2025-09-10', '17:53:48', '28800.00', '22');
INSERT INTO `home_record` VALUES ('34', '节水', '3.00', '0', '2025-09-10', '17:54:21', '0.00', '23');
INSERT INTO `home_record` VALUES ('35', '节水', '1.00', '20', '2025-09-10', '17:54:23', '400.00', '23');
INSERT INTO `home_record` VALUES ('36', '节水', '1121.00', '0', '2025-09-11', '17:21:42', '0.00', '1');
INSERT INTO `home_record` VALUES ('37', '节水', '1.00', '20', '2025-09-11', '17:21:43', '400.00', '1');
INSERT INTO `home_record` VALUES ('38', '节水', '1.00', '20', '2025-09-11', '17:21:44', '400.00', '1');
INSERT INTO `home_record` VALUES ('39', '节水', '1.00', '20', '2025-09-11', '17:21:45', '400.00', '1');
INSERT INTO `home_record` VALUES ('40', '节水', '1.00', '20', '2025-09-11', '17:21:46', '400.00', '1');
INSERT INTO `home_record` VALUES ('41', '衣物回收', '11.00', '1980', '2025-09-11', '17:21:50', '39600.00', '1');
INSERT INTO `home_record` VALUES ('42', '衣物回收', '11.00', '1980', '2025-09-11', '17:21:51', '39600.00', '1');
INSERT INTO `home_record` VALUES ('43', '衣物回收', '11.00', '1980', '2025-09-11', '17:21:52', '39600.00', '1');
INSERT INTO `home_record` VALUES ('44', '衣物回收', '1.00', '180', '2025-09-11', '17:21:52', '3600.00', '1');
INSERT INTO `home_record` VALUES ('45', '衣物回收', '1.00', '180', '2025-09-11', '17:21:53', '3600.00', '1');
INSERT INTO `home_record` VALUES ('46', '衣物回收', '1.00', '180', '2025-09-11', '17:21:54', '3600.00', '1');
INSERT INTO `home_record` VALUES ('47', '衣物回收', '1.00', '180', '2025-09-11', '17:21:54', '3600.00', '1');
INSERT INTO `home_record` VALUES ('48', '衣物回收', '1.00', '180', '2025-09-11', '17:21:55', '3600.00', '1');
INSERT INTO `home_record` VALUES ('49', '节电', '12.00', '760', '2025-09-11', '17:21:58', '38000.00', '1');
INSERT INTO `home_record` VALUES ('50', '节电', '1.00', '870', '2025-09-11', '17:21:58', '43500.00', '1');
INSERT INTO `home_record` VALUES ('51', '节电', '1.00', '870', '2025-09-11', '17:21:59', '43500.00', '1');
INSERT INTO `home_record` VALUES ('52', '节电', '1.00', '870', '2025-09-11', '17:21:59', '43500.00', '1');
INSERT INTO `home_record` VALUES ('53', '节电', '1.00', '870', '2025-01-11', '17:22:00', '43500.00', '1');
INSERT INTO `home_record` VALUES ('54', '节电', '1.00', '870', '2025-02-11', '17:22:00', '43500.00', '1');
INSERT INTO `home_record` VALUES ('55', '节电', '1.00', '870', '2025-04-11', '17:22:01', '43500.00', '1');
INSERT INTO `home_record` VALUES ('56', '节电', '1.00', '870', '2025-03-11', '17:22:01', '43500.00', '1');
INSERT INTO `home_record` VALUES ('57', '节电', '1.00', '870', '2025-05-11', '17:22:02', '43500.00', '1');
INSERT INTO `home_record` VALUES ('58', '节电', '1.00', '870', '2025-07-10', '17:22:02', '43500.00', '1');
INSERT INTO `home_record` VALUES ('59', '节电', '1.00', '870', '2025-09-11', '17:22:03', '43500.00', '1');
INSERT INTO `home_record` VALUES ('60', '节电', '1.00', '870', '2025-08-14', '17:22:03', '43500.00', '1');
INSERT INTO `home_record` VALUES ('61', '节电', '1.00', '870', '2025-06-04', '17:22:04', '43500.00', '1');
INSERT INTO `home_record` VALUES ('62', '衣物回收', '1.00', '180', '2025-09-11', '17:53:47', '3600.00', '109');
INSERT INTO `home_record` VALUES ('63', '衣物回收', '2.00', '360', '2025-09-11', '17:53:48', '7200.00', '109');
INSERT INTO `home_record` VALUES ('64', '衣物回收', '3.00', '540', '2025-09-11', '17:53:48', '10800.00', '109');
INSERT INTO `home_record` VALUES ('65', '衣物回收', '4.00', '720', '2025-09-11', '17:53:49', '14400.00', '109');
INSERT INTO `home_record` VALUES ('66', '衣物回收', '5.00', '900', '2025-09-11', '17:53:49', '18000.00', '109');
INSERT INTO `home_record` VALUES ('67', '衣物回收', '6.00', '1080', '2025-09-11', '17:53:49', '21600.00', '109');
INSERT INTO `home_record` VALUES ('68', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:49', '25200.00', '109');
INSERT INTO `home_record` VALUES ('69', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:49', '25200.00', '109');
INSERT INTO `home_record` VALUES ('70', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('71', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('72', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('73', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('74', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('75', '衣物回收', '7.00', '1260', '2025-09-11', '17:53:50', '25200.00', '109');
INSERT INTO `home_record` VALUES ('76', '衣物回收', '65.00', '11700', '2025-09-11', '17:53:51', '234000.00', '109');
INSERT INTO `home_record` VALUES ('77', '衣物回收', '636.00', '114480', '2025-09-11', '17:53:51', '2289600.00', '109');
INSERT INTO `home_record` VALUES ('78', '衣物回收', '47.00', '8460', '2025-09-11', '17:53:51', '169200.00', '109');
INSERT INTO `home_record` VALUES ('79', '衣物回收', '4.00', '720', '2025-09-11', '17:53:51', '14400.00', '109');
INSERT INTO `home_record` VALUES ('80', '衣物回收', '64.00', '11520', '2025-09-11', '17:53:51', '230400.00', '109');
INSERT INTO `home_record` VALUES ('81', '衣物回收', '47.00', '8460', '2025-09-11', '17:53:52', '169200.00', '109');
INSERT INTO `home_record` VALUES ('82', '衣物回收', '346.00', '62280', '2025-09-11', '17:53:52', '1245600.00', '109');
INSERT INTO `home_record` VALUES ('83', '衣物回收', '367.00', '66060', '2025-09-11', '17:53:52', '1321200.00', '109');
INSERT INTO `home_record` VALUES ('84', '衣物回收', '654.00', '117720', '2025-09-11', '17:53:52', '2354400.00', '109');
INSERT INTO `home_record` VALUES ('85', '衣物回收', '675.00', '121500', '2025-09-11', '17:53:52', '2430000.00', '109');
INSERT INTO `home_record` VALUES ('86', '衣物回收', '737.00', '132660', '2025-09-11', '17:53:53', '2653200.00', '109');
INSERT INTO `home_record` VALUES ('87', '衣物回收', '3445.00', '620100', '2025-09-11', '17:53:53', '12402000.00', '109');
INSERT INTO `home_record` VALUES ('88', '衣物回收', '65.00', '11700', '2025-09-11', '17:53:53', '234000.00', '109');
INSERT INTO `home_record` VALUES ('89', '衣物回收', '56.00', '10080', '2025-09-11', '17:53:53', '201600.00', '109');
INSERT INTO `home_record` VALUES ('90', '衣物回收', '62.00', '11160', '2025-09-11', '17:53:53', '223200.00', '109');
INSERT INTO `home_record` VALUES ('91', '衣物回收', '6.00', '1080', '2025-09-11', '17:53:54', '21600.00', '109');
INSERT INTO `home_record` VALUES ('92', '衣物回收', '6.00', '1080', '2025-09-11', '17:53:54', '21600.00', '109');
INSERT INTO `home_record` VALUES ('93', '衣物回收', '326.00', '58680', '2025-09-11', '17:53:54', '1173600.00', '109');
INSERT INTO `home_record` VALUES ('94', '衣物回收', '62.00', '11160', '2025-09-11', '17:53:54', '223200.00', '109');
INSERT INTO `home_record` VALUES ('95', '衣物回收', '6.00', '1080', '2025-09-11', '17:53:54', '21600.00', '109');
INSERT INTO `home_record` VALUES ('96', '衣物回收', '6.00', '1080', '2025-09-11', '17:53:54', '21600.00', '109');
INSERT INTO `home_record` VALUES ('97', '衣物回收', '62.00', '11160', '2025-09-11', '17:53:54', '223200.00', '109');
INSERT INTO `home_record` VALUES ('98', '衣物回收', '32.00', '5760', '2025-09-11', '17:53:55', '115200.00', '109');
INSERT INTO `home_record` VALUES ('99', '节水', '4.00', '0', '2025-09-11', '17:54:00', '0.00', '109');
INSERT INTO `home_record` VALUES ('100', '节水', '4.00', '0', '2025-09-11', '17:54:00', '0.00', '109');
INSERT INTO `home_record` VALUES ('101', '节水', '4.00', '0', '2025-09-11', '17:54:00', '0.00', '109');
INSERT INTO `home_record` VALUES ('102', '节水', '4.00', '0', '2025-09-11', '17:54:00', '0.00', '109');
INSERT INTO `home_record` VALUES ('103', '节水', '34.00', '0', '2025-09-11', '17:54:00', '0.00', '109');
INSERT INTO `home_record` VALUES ('104', '节水', '54.00', '0', '2025-09-11', '17:54:01', '0.00', '109');
INSERT INTO `home_record` VALUES ('105', '节水', '5434.00', '0', '2025-09-11', '17:54:01', '0.00', '109');
INSERT INTO `home_record` VALUES ('106', '节水', '43.00', '0', '2025-09-11', '17:54:02', '0.00', '109');
INSERT INTO `home_record` VALUES ('107', '节水', '4.00', '0', '2025-09-11', '17:54:02', '0.00', '109');
INSERT INTO `home_record` VALUES ('108', '节水', '4.00', '0', '2025-09-11', '17:54:02', '0.00', '109');
INSERT INTO `home_record` VALUES ('109', '节水', '4.00', '0', '2025-09-11', '17:54:02', '0.00', '109');
INSERT INTO `home_record` VALUES ('110', '节水', '4.00', '0', '2025-09-11', '17:54:02', '0.00', '109');
INSERT INTO `home_record` VALUES ('111', '节水', '44.00', '0', '2025-09-11', '17:54:03', '0.00', '109');
INSERT INTO `home_record` VALUES ('112', '节水', '4.00', '0', '2025-09-11', '17:54:03', '0.00', '109');
INSERT INTO `home_record` VALUES ('113', '节水', '4.00', '0', '2025-09-11', '17:54:03', '0.00', '109');
INSERT INTO `home_record` VALUES ('114', '节水', '4.00', '0', '2025-09-11', '17:54:03', '0.00', '109');
INSERT INTO `home_record` VALUES ('115', '节水', '4.00', '0', '2025-09-11', '17:54:03', '0.00', '109');
INSERT INTO `home_record` VALUES ('116', '节水', '4.00', '0', '2025-09-11', '17:54:04', '0.00', '109');
INSERT INTO `home_record` VALUES ('117', '节水', '5.00', '0', '2025-09-11', '17:54:04', '0.00', '109');
INSERT INTO `home_record` VALUES ('118', '节水', '5.00', '0', '2025-09-11', '17:54:04', '0.00', '109');
INSERT INTO `home_record` VALUES ('119', '节水', '5.00', '0', '2025-09-11', '17:54:04', '0.00', '109');
INSERT INTO `home_record` VALUES ('120', '节水', '3.00', '0', '2025-09-11', '17:54:04', '0.00', '109');
INSERT INTO `home_record` VALUES ('121', '节水', '43.00', '0', '2025-09-11', '17:54:05', '0.00', '109');
INSERT INTO `home_record` VALUES ('122', '节水', '41.00', '0', '2025-09-11', '17:54:05', '0.00', '109');
INSERT INTO `home_record` VALUES ('123', '节水', '45.00', '0', '2025-09-11', '17:54:05', '0.00', '109');
INSERT INTO `home_record` VALUES ('124', '节水', '45.00', '0', '2025-09-11', '17:54:05', '0.00', '109');
INSERT INTO `home_record` VALUES ('125', '节水', '45.00', '0', '2025-09-11', '17:54:05', '0.00', '109');
INSERT INTO `home_record` VALUES ('126', '节电', '3443.00', '0', '2025-09-11', '17:54:08', '0.00', '109');
INSERT INTO `home_record` VALUES ('127', '节电', '43.00', '450', '2025-09-11', '17:54:08', '22500.00', '109');
INSERT INTO `home_record` VALUES ('128', '节电', '1.00', '870', '2025-09-11', '17:54:08', '43500.00', '109');
INSERT INTO `home_record` VALUES ('129', '节电', '134.00', '0', '2025-09-11', '17:54:09', '0.00', '109');
INSERT INTO `home_record` VALUES ('130', '节电', '1.00', '870', '2025-09-11', '17:54:09', '43500.00', '109');
INSERT INTO `home_record` VALUES ('131', '节电', '5.00', '830', '2025-09-11', '17:54:09', '41500.00', '109');
INSERT INTO `home_record` VALUES ('132', '节电', '51.00', '370', '2025-09-11', '17:54:09', '18500.00', '109');
INSERT INTO `home_record` VALUES ('133', '节电', '5151.00', '0', '2025-09-11', '17:54:10', '0.00', '109');
INSERT INTO `home_record` VALUES ('134', '节电', '4.00', '840', '2025-09-11', '17:54:10', '42000.00', '109');
INSERT INTO `home_record` VALUES ('135', '节电', '54.00', '340', '2025-09-11', '17:54:10', '17000.00', '109');
INSERT INTO `home_record` VALUES ('136', '节电', '45.00', '430', '2025-09-11', '17:54:10', '21500.00', '109');
INSERT INTO `home_record` VALUES ('137', '节电', '54.00', '340', '2025-09-11', '17:54:10', '17000.00', '109');
INSERT INTO `home_record` VALUES ('138', '节电', '45.00', '430', '2025-09-11', '17:54:11', '21500.00', '109');
INSERT INTO `home_record` VALUES ('139', '节电', '54.00', '340', '2025-09-11', '17:54:11', '17000.00', '109');
INSERT INTO `home_record` VALUES ('140', '节电', '5.00', '830', '2025-09-11', '17:54:11', '41500.00', '109');
INSERT INTO `home_record` VALUES ('141', '节电', '445.00', '0', '2025-09-11', '17:54:11', '0.00', '109');
INSERT INTO `home_record` VALUES ('142', '节电', '54.00', '340', '2025-09-11', '17:54:11', '17000.00', '109');
INSERT INTO `home_record` VALUES ('143', '节电', '5.00', '830', '2025-09-11', '17:54:12', '41500.00', '109');
INSERT INTO `home_record` VALUES ('144', '节电', '445.00', '0', '2025-09-11', '17:54:12', '0.00', '109');
INSERT INTO `home_record` VALUES ('145', '节电', '5.00', '830', '2025-09-11', '17:54:12', '41500.00', '109');
INSERT INTO `home_record` VALUES ('146', '节电', '44.00', '440', '2025-09-11', '17:54:12', '22000.00', '109');
INSERT INTO `home_record` VALUES ('147', '节电', '54.00', '340', '2025-09-11', '17:54:12', '17000.00', '109');
INSERT INTO `home_record` VALUES ('148', '节电', '5.00', '830', '2025-09-11', '17:54:13', '41500.00', '109');
INSERT INTO `home_record` VALUES ('149', '节电', '45.00', '430', '2025-09-11', '17:54:13', '21500.00', '109');
INSERT INTO `home_record` VALUES ('150', '节电', '4545.00', '0', '2025-09-11', '17:54:13', '0.00', '109');
INSERT INTO `home_record` VALUES ('151', '节电', '45.00', '430', '2025-09-11', '17:54:13', '21500.00', '109');
INSERT INTO `manager` VALUES ('admin01', '123456', '1', '正常');
INSERT INTO `manager` VALUES ('admin02', '123456', '2', '禁用');
INSERT INTO `medal` VALUES ('1', '骑行达人', '骑行三次', '1', 'app.media.medal2_1', '1');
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
INSERT INTO `medal` VALUES ('8', '节水达人', '节水三次', '1', 'app.media.medal6_1', '0');
INSERT INTO `medal_user_info` VALUES ('4', '2025-09-10', '21', '1');
INSERT INTO `medal_user_info` VALUES ('5', '2025-09-11', '1', '8');
INSERT INTO `medal_user_info` VALUES ('6', '2025-09-11', '1', '6');
INSERT INTO `medal_user_info` VALUES ('7', '2025-09-12', '1', '2');
INSERT INTO `medal_user_info` VALUES ('8', '2025-03-11', '1', '7');
INSERT INTO `medal_user_info` VALUES ('9', '2025-07-14', '1', '4');
INSERT INTO `orders` VALUES ('777342301', '1', '北京市海淀区中关村大街1号', '1', '1000.00', '0.00', '杨帆', '13800138001', '暂无', '2025-09-12', '待发货');
INSERT INTO `orders` VALUES ('777342302', '1', '上海市浦东新区陆家嘴环路1000号', '1', '0.00', '15.70', '徐静', '13800138002', '京东物流', '2025-09-12', '申请退款');
INSERT INTO `orders` VALUES ('777342303', '1', '广州市天河区天河路228号', '1', '1000.00', '0.00', '李娜', '13800138003', '京东物流', '2025-09-12', '已退款');
INSERT INTO `orders` VALUES ('777342304', '1', '深圳市南山区科技园科苑路8号', '1', '0.00', '18.20', '周华', '13800138004', '京东物流', '2025-09-12', '已收货');
INSERT INTO `orders` VALUES ('777342305', '1', '杭州市西湖区文三路90号', '1', '1000.00', '0.00', '孙志明', '13800138005', '京东物流', '2025-09-12', '运输中');
INSERT INTO `orders` VALUES ('777342306', '2', '南京市鼓楼区中山路18号', '6', '500.00', '0.00', '刘明', '13800138006', '暂无', '2025-09-12', '待发货');
INSERT INTO `orders` VALUES ('777342307', '3', '成都市锦江区东大街下东大街段258号', '7', '0.00', '19.80', '吴九', '13800138007', '暂无', '2025-09-12', '申请退款');
INSERT INTO `orders` VALUES ('777342308', '4', '武汉市江汉区解放大道688号', '8', '1000.00', '0.00', '郑十', '13800138008', '京东物流', '2025-09-12', '已退款');
INSERT INTO `orders` VALUES ('777342309', '5', '重庆市渝中区邹容路100号', '9', '0.00', '17.50', '钱十一', '13800138009', '京东物流', '2025-09-12', '已收货');
INSERT INTO `orders` VALUES ('777342310', '6', '西安市雁塔区长安中路123号', '10', '500.00', '0.00', '李十二', '13800138010', '京东物流', '2025-09-12', '运输中');
INSERT INTO `orders` VALUES ('777342311', '11', '天津市和平区南京路189号', '11', '500.00', '0.00', '刘明', '13900139001', '暂无', '2025-09-11', '待发货');
INSERT INTO `orders` VALUES ('777342312', '12', '苏州市姑苏区干将东路288号', '12', '0.00', '18.70', '陈晓', '13900139002', '圆通速递', '2025-09-11', '申请退款');
INSERT INTO `orders` VALUES ('777342313', '13', '长沙市芙蓉区五一大道618号', '13', '0.00', '24.80', '杨帆', '13900139003', '圆通速递', '2025-09-11', '已退款');
INSERT INTO `orders` VALUES ('777342314', '14', '郑州市金水区花园路86号', '14', '0.00', '16.90', '黄伟', '13900139004', '圆通速递', '2025-09-11', '已收货');
INSERT INTO `orders` VALUES ('777342315', '15', '宁波市海曙区中山东路188号', '15', '1000.00', '0.00', '徐静', '13900139005', '圆通速递', '2025-09-11', '运输中');
INSERT INTO `orders` VALUES ('777342316', '16', '无锡市梁溪区中山路318号', '16', '300.00', '0.00', '周涛', '13900139006', '暂无', '2025-09-11', '待发货');
INSERT INTO `orders` VALUES ('777342317', '17', '佛山市禅城区祖庙路56号', '17', '0.00', '22.10', '林婷', '13900139007', '圆通速递', '2025-09-11', '申请退款');
INSERT INTO `orders` VALUES ('777342318', '18', '东莞市南城区鸿福路200号', '18', '1000.00', '0.00', '郭强', '13900139008', '圆通速递', '2025-09-11', '已退款');
INSERT INTO `orders` VALUES ('777342319', '19', '青岛市市南区香港中路76号', '19', '0.00', '20.30', '孙丽', '13900139009', '圆通速递', '2025-09-11', '已收货');
INSERT INTO `orders` VALUES ('777342320', '20', '大连市中山区人民路1号', '20', '300.00', '0.00', '赵刚', '13900139010', '圆通速递', '2025-09-11', '运输中');
INSERT INTO `orders` VALUES ('777342321', '21', '济南市历下区泉城路111号', '21', '0.00', '35.20', '王建国', '13900139011', '暂无', '2025-09-10', '待发货');
INSERT INTO `orders` VALUES ('777342322', '22', '福州市鼓楼区八一七北路88号', '22', '300.00', '0.00', '陈小红', '13900139012', '圆通速递', '2025-09-10', '申请退款');
INSERT INTO `orders` VALUES ('777342323', '23', '合肥市包河区徽州大道666号', '23', '0.00', '26.90', '张伟', '13900139013', '圆通速递', '2025-09-10', '已退款');
INSERT INTO `orders` VALUES ('777342324', '24', '厦门市思明区湖滨南路123号', '24', '300.00', '0.00', '李娜', '13900139014', '圆通速递', '2025-09-10', '已收货');
INSERT INTO `orders` VALUES ('777342325', '25', '昆明市官渡区北京路985号', '25', '0.00', '31.80', '刘建军', '13900139015', '圆通速递', '2025-09-10', '运输中');
INSERT INTO `orders` VALUES ('777342326', '26', '南宁市青秀区民族大道188号', '26', '600.00', '0.00', '黄晓明', '13900139016', '暂无', '2025-09-10', '待发货');
INSERT INTO `orders` VALUES ('777342327', '27', '贵阳市云岩区中华中路258号', '27', '0.00', '24.30', '周华', '13900139017', '圆通速递', '2025-09-10', '申请退款');
INSERT INTO `orders` VALUES ('777342328', '28', '石家庄市长安区中山东路216号', '28', '600.00', '0.00', '王丽华', '13900139018', '暂无', '2025-09-09', '待发货');
INSERT INTO `orders` VALUES ('777342329', '29', '太原市迎泽区解放路328号', '29', '0.00', '20.10', '张建国', '13900139019', '圆通速递', '2025-09-09', '申请退款');
INSERT INTO `orders` VALUES ('777342330', '30', '长春市朝阳区重庆路128号', '30', '600.00', '0.00', '李志强', '13900139020', '圆通速递', '2025-09-09', '已退款');
INSERT INTO `orders` VALUES ('777342331', '31', '哈尔滨市道里区中央大街189号', '31', '0.00', '22.50', '刘婷婷', '13900139021', '圆通速递', '2025-09-09', '已收货');
INSERT INTO `orders` VALUES ('777342332', '32', '兰州市城关区天水南路86号', '32', '600.00', '0.00', '陈志伟', '13900139022', '圆通速递', '2025-09-09', '运输中');
INSERT INTO `orders` VALUES ('777342333', '33', '西宁市城西区西关大街46号', '33', '0.00', '0.00', '杨丽娜', '13900139023', '暂无', '2025-09-09', '待发货');
INSERT INTO `orders` VALUES ('777342334', '34', '银川市兴庆区解放东街258号', '34', '0.00', '27.90', '赵卫国', '13900139024', '圆通速递', '2025-09-09', '申请退款');
INSERT INTO `orders` VALUES ('777342335', '35', '乌鲁木齐市天山区中山路88号', '35', '800.00', '0.00', '孙志明', '13900139025', '圆通速递', '2025-09-09', '已退款');
INSERT INTO `orders` VALUES ('777342336', '36', '长沙市岳麓区麓山南路932号', '36', '0.00', '25.80', '王明', '13900139026', '暂无', '2025-09-08', '待发货');
INSERT INTO `orders` VALUES ('777342337', '37', '成都市武侯区科华北路123号', '37', '800.00', '0.00', '李华', '13900139027', '圆通速递', '2025-09-08', '申请退款');
INSERT INTO `orders` VALUES ('777342338', '38', '武汉市武昌区中南路99号', '38', '0.00', '19.70', '张强', '13900139028', '圆通速递', '2025-09-08', '已收货');
INSERT INTO `orders` VALUES ('777342339', '39', '南京市玄武区珠江路455号', '39', '800.00', '0.00', '刘芳', '13900139029', '圆通速递', '2025-09-08', '运输中');
INSERT INTO `orders` VALUES ('777342340', '40', '北京市朝阳区建国门外大街1号', '40', '0.00', '28.50', '王静', '13900139030', '暂无', '2025-09-13', '待发货');
INSERT INTO `orders` VALUES ('777342341', '41', '上海市静安区南京西路1266号', '41', '800.00', '0.00', '李伟', '13900139031', '圆通速递', '2025-09-13', '申请退款');
INSERT INTO `orders` VALUES ('777342342', '42', '广州市越秀区中山五路68号', '42', '0.00', '22.30', '张敏', '13900139032', '圆通速递', '2025-09-13', '已收货');
INSERT INTO `orders` VALUES ('777342343', '43', '深圳市福田区深南大道6008号', '43', '800.00', '0.00', '刘洋', '13900139033', '圆通速递', '2025-09-13', '运输中');
INSERT INTO `orders` VALUES ('777342344', '44', '杭州市拱墅区莫干山路266号', '44', '0.00', '31.80', '陈晨', '13900139034', '暂无', '2025-09-13', '待发货');
INSERT INTO `orders` VALUES ('777342345', '45', '重庆市渝北区红锦大道18号', '45', '200.00', '0.00', '杨帆', '13900139035', '圆通速递', '2025-09-13', '申请退款');
INSERT INTO `orders` VALUES ('777342346', '46', '西安市未央区未央路168号', '46', '0.00', '26.40', '赵婷', '13900139036', '圆通速递', '2025-09-13', '已退款');
INSERT INTO `orders` VALUES ('777342347', '47', '青岛市崂山区香港东路23号', '47', '200.00', '0.00', '周强', '13900139037', '圆通速递', '2025-09-13', '已收货');
INSERT INTO `orders` VALUES ('777342348', '48', '大连市沙河口区西安路107号', '48', '0.00', '29.70', '孙丽', '13900139038', '圆通速递', '2025-09-13', '运输中');
INSERT INTO `orders` VALUES ('777342349', '49', '宁波市江北区人民路132号', '49', '200.00', '0.00', '钱勇', '13900139039', '暂无', '2025-09-13', '待发货');
INSERT INTO `orders` VALUES ('777342350', '50', '厦门市湖里区嘉禾路398号', '50', '0.00', '24.10', '郑华', '13900139040', '圆通速递', '2025-09-13', '申请退款');
INSERT INTO `orders` VALUES ('777342351', '51', '成都市锦江区总府路29号', '51', '200.00', '0.00', '林峰', '13900139041', '圆通速递', '2025-09-13', '已退款');
INSERT INTO `orders` VALUES ('777342352', '52', '武汉市江岸区解放大道688号', '52', '0.00', '27.90', '黄静', '13900139042', '圆通速递', '2025-09-13', '已收货');
INSERT INTO `orders` VALUES ('777342353', '53', '南京市鼓楼区北京西路2号', '53', '200.00', '0.00', '吴刚', '13900139043', '圆通速递', '2025-09-13', '运输中');
INSERT INTO `orders` VALUES ('777342354', '54', '苏州市工业园区星海街188号', '54', '0.00', '33.50', '周婷', '13900139044', '暂无', '2025-09-13', '待发货');
INSERT INTO `travel_record` VALUES ('13', '公交', '2025-05-19', '14:32:24', '10.00', 'xiongan', 'qinhuangdao', 'haoyuan', '40', '800.00', '21');
INSERT INTO `travel_record` VALUES ('14', '地铁', '2025-09-12', '14:33:38', '5.00', 'ziyundongyuan', 'shixundalou', 'henlei', '10', '200.00', '21');
INSERT INTO `travel_record` VALUES ('15', '自行车', '2025-01-07', '14:34:56', '10.00', 'honkaiimpact', 'zonlesszonezero', 'starrail', '80', '1600.00', '21');
INSERT INTO `travel_record` VALUES ('16', '步行', '2025-10-26', '14:35:12', '7.00', '111', '222', '333', '56', '1120.00', '21');
INSERT INTO `travel_record` VALUES ('17', '拼车', '2025-12-25', '14:35:44', '8.00', 'home', 'company', '6', '48', '960.00', '21');
INSERT INTO `travel_record` VALUES ('18', '公交', '2025-12-18', '14:48:56', '100000.00', '111', '111', '111', '400000', '8000000.00', '21');
INSERT INTO `travel_record` VALUES ('19', '自行车', '2025-12-24', '14:50:40', '111.00', '111', '111', '111', '888', '17760.00', '21');
INSERT INTO `travel_record` VALUES ('20', '自行车', '2025-03-05', '14:50:47', '111.00', '111', '111', '111', '888', '17760.00', '21');
INSERT INTO `travel_record` VALUES ('21', '步行', '2025-05-09', '14:54:57', '111.00', '111', '111', '111', '888', '17760.00', '22');
INSERT INTO `travel_record` VALUES ('22', '步行', '2025-12-30', '14:55:04', '222.00', '222', '222', '222', '1776', '35520.00', '22');
INSERT INTO `travel_record` VALUES ('23', '公交', '2025-10-10', '14:55:12', '444.00', '444', '444', '444', '1776', '35520.00', '22');
INSERT INTO `travel_record` VALUES ('24', '自行车', '2025-03-23', '15:00:43', '141.00', 'tr', 'bsr', 'b rd', '1128', '22560.00', '23');
INSERT INTO `travel_record` VALUES ('25', '公交', '2025-06-17', '15:00:56', '12.00', 'ff', 'fff', 'fff', '48', '960.00', '23');
INSERT INTO `travel_record` VALUES ('26', '自行车', '2025-10-29', '15:01:04', '32.00', 'ny', 'nyt', 'fe', '256', '5120.00', '23');
INSERT INTO `travel_record` VALUES ('27', '地铁', '2025-01-20', '15:32:10', '111.00', 'ihc', 'ev', 'b er', '222', '4440.00', '24');
INSERT INTO `travel_record` VALUES ('28', '自行车', '2025-02-11', '14:15:01', '85.00', '', '', '', '680', '13600.00', '21');
INSERT INTO `travel_record` VALUES ('29', '地铁', '2025-06-11', '14:34:31', '85.00', '大北门', '中央公园', '', '170', '3400.00', '21');
INSERT INTO `travel_record` VALUES ('30', '地铁', '2025-07-17', '14:47:48', '3.20', '五一广场', '中央公园', '', '6', '128.00', '25');
INSERT INTO `travel_record` VALUES ('31', '自行车', '2025-07-25', '14:48:12', '4.30', '火车站', '旅游景点', '车流量较大，请注意安全', '32', '688.00', '25');
INSERT INTO `travel_record` VALUES ('32', '自行车', '2025-12-24', '14:48:15', '4.30', '火车站', '旅游景点', '车流量较大，请注意安全', '32', '688.00', '25');
INSERT INTO `travel_record` VALUES ('33', '自行车', '2025-10-14', '14:48:17', '2.50', '中央公园', '商业中心', '途经城市广场，风景优美', '16', '400.00', '25');
INSERT INTO `travel_record` VALUES ('34', '地铁', '2025-07-14', '17:20:44', '15.00', '大学城', '中央公园', '', '30', '600.00', '1');
INSERT INTO `travel_record` VALUES ('35', '地铁', '2025-12-08', '17:20:49', '15.00', '大学城', '五一广场', '', '30', '600.00', '1');
INSERT INTO `travel_record` VALUES ('36', '地铁', '2025-01-21', '17:20:50', '100.00', '大学城', '五一广场', '', '200', '4000.00', '1');
INSERT INTO `travel_record` VALUES ('37', '地铁', '2025-03-02', '17:20:51', '50.00', '大学城', '五一广场', '', '100', '2000.00', '1');
INSERT INTO `travel_record` VALUES ('38', '自行车', '2025-11-22', '17:20:57', '3.20', '科技园', '购物中心', '有专用自行车道，安全便捷', '24', '512.00', '1');
INSERT INTO `travel_record` VALUES ('39', '步行', '2025-04-26', '17:21:04', '0.00', '', '', '', '0', '0.32', '1');
INSERT INTO `travel_record` VALUES ('40', '公交', '2025-03-12', '17:21:19', '8.50', '人民广场站', '火车站', '', '32', '680.00', '1');
INSERT INTO `travel_record` VALUES ('41', '公交', '2025-10-02', '17:22:39', '5.20', '中央公园站', '科技园站', '', '20', '416.00', '1');
INSERT INTO `travel_record` VALUES ('42', '地铁', '2025-03-17', '17:52:36', '100.00', '大北门', '火车站', '', '200', '4000.00', '109');
INSERT INTO `travel_record` VALUES ('43', '地铁', '2025-03-03', '17:52:37', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('44', '地铁', '2025-10-13', '17:52:38', '100.00', '大北门', '火车站', '', '200', '4000.00', '109');
INSERT INTO `travel_record` VALUES ('45', '地铁', '2025-05-28', '17:52:40', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('46', '地铁', '2025-08-24', '17:52:41', '100.00', '大北门', '火车站', '', '200', '4000.00', '109');
INSERT INTO `travel_record` VALUES ('47', '地铁', '2025-02-25', '17:52:43', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('48', '地铁', '2025-10-22', '17:52:44', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('49', '地铁', '2025-03-22', '17:52:45', '50.00', '大北门', '火车站', '', '100', '2000.00', '109');
INSERT INTO `travel_record` VALUES ('50', '地铁', '2025-04-20', '17:52:46', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('51', '地铁', '2025-05-01', '17:52:46', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('52', '地铁', '2025-11-28', '17:52:48', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('53', '地铁', '2025-10-27', '17:52:51', '0.50', '大北门', '火车站', '', '0', '20.00', '109');
INSERT INTO `travel_record` VALUES ('54', '地铁', '2025-01-17', '17:52:52', '0.50', '大北门', '火车站', '', '0', '20.00', '109');
INSERT INTO `travel_record` VALUES ('55', '地铁', '2025-01-04', '17:52:54', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('56', '地铁', '2025-09-02', '17:52:55', '4.80', '大北门', '火车站', '', '8', '192.00', '109');
INSERT INTO `travel_record` VALUES ('57', '地铁', '2025-03-24', '17:52:56', '50.00', '大北门', '火车站', '', '100', '2000.00', '109');
INSERT INTO `travel_record` VALUES ('58', '地铁', '2025-04-09', '17:52:57', '1.50', '大北门', '火车站', '', '2', '60.00', '109');
INSERT INTO `travel_record` VALUES ('59', '地铁', '2025-04-22', '17:52:59', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('60', '地铁', '2025-01-11', '17:53:00', '4.80', '大北门', '火车站', '', '8', '192.00', '109');
INSERT INTO `travel_record` VALUES ('61', '地铁', '2025-07-31', '17:53:02', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('62', '地铁', '2025-05-06', '17:53:03', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('63', '地铁', '2025-07-09', '17:53:04', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('64', '地铁', '2025-03-02', '17:53:05', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('65', '地铁', '2025-11-01', '17:53:06', '15.00', '大北门', '火车站', '', '30', '600.00', '109');
INSERT INTO `travel_record` VALUES ('66', '地铁', '2025-09-10', '17:53:07', '1.50', '大北门', '火车站', '', '2', '60.00', '109');
INSERT INTO `travel_record` VALUES ('67', '地铁', '2025-01-30', '17:53:08', '85.00', '大北门', '火车站', '', '170', '3400.00', '109');
INSERT INTO `travel_record` VALUES ('68', '自行车', '2025-07-24', '17:53:13', '3.20', '科技园', '购物中心', '有专用自行车道，安全便捷', '24', '512.00', '109');
INSERT INTO `travel_record` VALUES ('69', '自行车', '2025-03-30', '17:53:14', '3.20', '科技园', '购物中心', '有专用自行车道，安全便捷', '24', '512.00', '109');
INSERT INTO `travel_record` VALUES ('70', '自行车', '2025-10-17', '17:53:15', '4.30', '火车站', '旅游景点', '车流量较大，请注意安全', '32', '688.00', '109');
INSERT INTO `travel_record` VALUES ('71', '自行车', '2025-08-18', '17:53:17', '3.20', '科技园', '购物中心', '有专用自行车道，安全便捷', '24', '512.00', '109');
INSERT INTO `travel_record` VALUES ('72', '自行车', '2025-10-07', '17:53:18', '2.50', '中央公园', '商业中心', '途经城市广场，风景优美', '16', '400.00', '109');
INSERT INTO `travel_record` VALUES ('73', '自行车', '2025-11-07', '17:53:19', '4.30', '火车站', '旅游景点', '车流量较大，请注意安全', '32', '688.00', '109');
INSERT INTO `travel_record` VALUES ('74', '自行车', '2025-05-22', '17:53:21', '2.50', '中央公园', '商业中心', '途经城市广场，风景优美', '16', '400.00', '109');
INSERT INTO `travel_record` VALUES ('75', '自行车', '2025-05-17', '17:53:22', '1.80', '住宅区', '地铁站', '人流较少，适合新手骑行', '8', '288.00', '109');
INSERT INTO `travel_record` VALUES ('76', '自行车', '2025-07-09', '17:53:23', '2.50', '中央公园', '商业中心', '途经城市广场，风景优美', '16', '400.00', '109');
INSERT INTO `travel_record` VALUES ('77', '自行车', '2025-10-20', '17:53:24', '1.50', '大学校园', '体育馆', '沿途有休息区，可随时停靠', '8', '240.00', '109');
INSERT INTO `travel_record` VALUES ('78', '自行车', '2025-03-15', '17:53:25', '2.50', '中央公园', '商业中心', '途经城市广场，风景优美', '16', '400.00', '109');
INSERT INTO `travel_record` VALUES ('79', '步行', '2025-04-25', '17:53:29', '0.00', '', '', '', '0', '0.16', '109');
INSERT INTO `travel_record` VALUES ('80', '公交', '2025-11-20', '17:53:37', '5.20', '中央公园站', '科技园站', '', '20', '416.00', '1');
INSERT INTO `travel_record` VALUES ('81', '地铁', '2025-09-12', '16:28:43', '15.00', '大北门', '大南门', '', '30', '600.00', '1');
INSERT INTO `travel_record` VALUES ('82', '自行车', '2025-09-12', '16:28:49', '1.50', '大学校园', '体育馆', '沿途有休息区，可随时停靠', '8', '240.00', '1');
INSERT INTO `travel_record` VALUES ('83', '步行', '2025-09-12', '16:28:56', '0.00', '', '', '', '0', '0.32', '1');
INSERT INTO `travel_record` VALUES ('84', '公交', '2025-09-12', '16:29:05', '8.50', '人民广场站', '火车站', '', '32', '680.00', '1');
INSERT INTO `travel_record` VALUES ('85', '公交', '2025-09-12', '16:29:52', '8.50', '人民广场站', '火车站', '', '32', '680.00', '1');
INSERT INTO `user_comments` VALUES ('1', '21', '21', '27', '要哈气了', '2025-09-10 14:45:40', '1');
INSERT INTO `user_comments` VALUES ('2', '22', '21', '27', '像一头雄狮在巡视自己的领地', '2025-09-10 14:57:07', '1');
INSERT INTO `user_comments` VALUES ('3', '22', '22', '28', '这也不是企鹅啊', '2025-09-10 14:57:43', '1');
INSERT INTO `user_comments` VALUES ('4', '23', '22', '28', '666田鼠变成企鹅了', '2025-09-10 15:02:05', '1');
INSERT INTO `user_comments` VALUES ('5', '21', '23', '29', '我坐戏子楼台前', '2025-09-10 15:04:31', '1');
INSERT INTO `user_comments` VALUES ('6', '24', '22', '28', '好丑的老鼠', '2025-09-10 15:33:11', '-1');
INSERT INTO `user_comments` VALUES ('7', '24', '21', '27', '这种基米要被大狗嚼的', '2025-09-10 15:33:51', '-1');
INSERT INTO `user_comments` VALUES ('8', '1', '24', '30', '111', '2025-09-11 17:16:44', '1');
INSERT INTO `user_comments` VALUES ('9', '1', '23', '29', '111', '2025-09-11 17:18:08', '1');
INSERT INTO `user_comments` VALUES ('10', '1', '23', '29', '111', '2025-09-11 17:18:12', '1');
INSERT INTO `user_info` VALUES ('1', 'Duan', '123456', '河北秦皇岛', '16633375751', '测试人员', 'app.media.head1', '2025-01-01 17:06:24', '正常');
INSERT INTO `user_info` VALUES ('21', 'qzk', '123456', '111', '13933680208', null, 'app.media.head1', '2025-09-09 14:29:58', '正常');
INSERT INTO `user_info` VALUES ('22', 'qzk01', '123456', null, '13344556688', null, 'app.media.head2', '2025-09-10 14:54:10', '正常');
INSERT INTO `user_info` VALUES ('23', 'qzk02', '123456', null, '17732903178', null, 'app.media.head3', '2025-09-08 15:00:05', '正常');
INSERT INTO `user_info` VALUES ('24', 'qzk03', '123456', null, '13933680207', null, 'app.media.head4', '2025-09-10 15:29:12', '正常');
INSERT INTO `user_info` VALUES ('25', '刘慈欣', 'sljq5413', null, '18604847148', null, null, '2025-09-11 14:47:17', '正常');
INSERT INTO `user_info` VALUES ('26', '张三', 'a1B3k7m9', null, '15543739785', null, null, '2024-09-15 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('27', '李四', 'p5Q7r9t2', null, '17317485731', null, null, '2024-09-22 14:15:00', '正常');
INSERT INTO `user_info` VALUES ('28', '王五', 'x3Y5z7A9', null, '13748155113', null, null, '2024-10-05 10:45:00', '正常');
INSERT INTO `user_info` VALUES ('29', '赵六', 'b2C4d6f8', null, '18014877099', null, null, '2024-10-18 16:20:00', '正常');
INSERT INTO `user_info` VALUES ('30', '钱七', 'g4H6j8k0', null, '13542038658', null, null, '2024-11-02 09:10:00', '正常');
INSERT INTO `user_info` VALUES ('31', '孙八', 'l6M8n0p2', null, '17106814905', null, null, '2024-11-15 15:30:00', '正常');
INSERT INTO `user_info` VALUES ('32', '周九', 'q8R0s2t4', null, '15553379037', null, null, '2024-11-28 11:50:00', '正常');
INSERT INTO `user_info` VALUES ('33', '吴十', 'u4V6w8x0', null, '13189609848', null, null, '2024-12-10 17:25:00', '正常');
INSERT INTO `user_info` VALUES ('34', '郑一', 'y6Z8a0b2', null, '13120818858', null, null, '2024-12-23 08:40:00', '正常');
INSERT INTO `user_info` VALUES ('35', '王华', 'c4D6e8f0', null, '15722023384', null, null, '2025-01-05 14:10:00', '正常');
INSERT INTO `user_info` VALUES ('36', '李明', 'g6H8j0k2', null, '13564484855', null, null, '2025-01-18 10:30:00', '正常');
INSERT INTO `user_info` VALUES ('37', '张伟', 'l8M0n2p4', null, '19963581080', null, null, '2025-01-30 16:45:00', '正常');
INSERT INTO `user_info` VALUES ('38', '刘强', 'q0R2s4t6', null, '13272343835', null, null, '2025-02-12 09:50:00', '正常');
INSERT INTO `user_info` VALUES ('39', '陈杰', 'u2V4w6x8', null, '18234506251', null, null, '2025-02-25 15:20:00', '正常');
INSERT INTO `user_info` VALUES ('40', '杨军', 'y4Z6a8b0', null, '15307612006', null, null, '2025-03-10 11:40:00', '正常');
INSERT INTO `user_info` VALUES ('41', '黄伟', 'c6D8e0f2', null, '18809821110', null, null, '2025-03-22 17:10:00', '正常');
INSERT INTO `user_info` VALUES ('42', '赵娜', 'g8H0j2k4', null, '15274053051', null, null, '2025-04-05 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('43', '吴芳', 'l0M2n4p6', null, '13354876249', null, null, '2025-04-18 14:50:00', '正常');
INSERT INTO `user_info` VALUES ('44', '周敏', 'q2R4s6t8', null, '15954109291', null, null, '2025-04-30 10:20:00', '正常');
INSERT INTO `user_info` VALUES ('45', '郑丽', 'u4V6w8x0', null, '13518706329', null, null, '2025-05-12 16:40:00', '正常');
INSERT INTO `user_info` VALUES ('46', '孙静', 'y6Z8a0b2', null, '15218648461', null, null, '2025-05-25 09:10:00', '正常');
INSERT INTO `user_info` VALUES ('47', '徐洋', 'c8D0e2f4', null, '17521397204', null, null, '2025-06-07 15:30:00', '正常');
INSERT INTO `user_info` VALUES ('48', '马丽', 'g0H2j4k6', null, '17303114484', null, null, '2025-06-20 11:50:00', '正常');
INSERT INTO `user_info` VALUES ('49', '朱强', 'l2M4n6p8', null, '15051576729', null, null, '2025-07-03 17:20:00', '正常');
INSERT INTO `user_info` VALUES ('50', '胡伟', 'q4R6s8t0', null, '13765691180', null, null, '2025-07-16 08:40:00', '正常');
INSERT INTO `user_info` VALUES ('51', '郭峰', 'u6V8w0x2', null, '18839588826', null, null, '2025-07-29 14:10:00', '正常');
INSERT INTO `user_info` VALUES ('52', '林辉', 'y8Z0a2b4', null, '13910041329', null, null, '2025-08-10 10:30:00', '正常');
INSERT INTO `user_info` VALUES ('53', '何芳', 'c0D2e4f6', null, '18615576093', null, null, '2025-08-23 16:50:00', '正常');
INSERT INTO `user_info` VALUES ('54', '高杰', 'g2H4j6k8', null, '18039297930', null, null, '2025-09-05 09:20:00', '正常');
INSERT INTO `user_info` VALUES ('55', '罗娜', 'l4M6n8p0', null, '18090554570', null, null, '2025-09-11 11:30:00', '正常');
INSERT INTO `user_info` VALUES ('56', 'David', 'q6R8s0t2', null, '13453814891', null, null, '2024-09-03 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('57', 'Emma', 'u8V0w2x4', null, '18655853011', null, null, '2024-09-10 08:20:00', '正常');
INSERT INTO `user_info` VALUES ('58', 'Michael', 'y0Z2a4b6', null, '13128776749', null, null, '2024-09-17 14:35:00', '正常');
INSERT INTO `user_info` VALUES ('59', 'Sarah', 'c2D4e6f8', null, '13264701144', null, null, '2024-09-24 10:50:00', '正常');
INSERT INTO `user_info` VALUES ('60', 'Robert', 'g4H6j8k0', null, '18105817749', null, null, '2024-10-01 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('61', 'Jennifer', 'l6M8n0p2', null, '18214702934', null, null, '2024-10-08 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('62', 'William', 'q8R0s2t4', null, '18867403962', null, null, '2024-10-15 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('63', 'Elizabeth', 'u4V6w8x0', null, '15339166382', null, null, '2024-10-22 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('64', 'James', 'y6Z8a0b2', null, '13148232982', null, null, '2024-10-29 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('65', 'Linda', 'c8D0e2f4', null, '17732201263', null, null, '2024-11-05 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('66', 'Richard', 'g0H2j4k6', null, '15849734988', null, null, '2024-11-12 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('67', 'Patricia', 'l2M4n6p8', null, '19853762567', null, null, '2024-11-19 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('68', 'Joseph', 'q4R6s8t0', null, '17845491578', null, null, '2024-11-26 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('69', 'Barbara', 'u6V8w0x2', null, '18179573656', null, null, '2024-12-03 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('70', 'Thomas', 'y8Z0a2b4', null, '15765892456', null, null, '2024-12-10 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('71', 'Susan', 'c0D2e4f6', null, '18471126100', null, null, '2024-12-17 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('72', 'Daniel', 'g2H4j6k8', null, '13236884951', null, null, '2024-12-24 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('73', 'Jessica', 'l4M6n8p0', null, '18393003857', null, null, '2025-01-07 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('74', 'Paul', 'q6R8s0t2', null, '15239153612', null, null, '2025-01-14 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('75', 'Sarah', 'u8V0w2x4', null, '13414882872', null, null, '2025-01-21 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('76', 'Kevin', 'y0Z2a4b6', null, '13284105266', null, null, '2025-01-28 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('77', 'Lisa', 'c2D4e6f8', null, '18678681212', null, null, '2025-02-04 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('78', 'George', 'g4H6j8k0', null, '17691367159', null, null, '2025-02-11 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('79', 'Nancy', 'l6M8n0p2', null, '15986979237', null, null, '2025-02-18 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('80', 'Edward', 'q8R0s2t4', null, '17226916022', null, null, '2025-02-25 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('81', 'Betty', 'u4V6w8x0', null, '19927172403', null, null, '2025-03-04 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('82', 'Jason', 'y6Z8a0b2', null, '17124179646', null, null, '2025-03-11 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('83', 'Maria', 'c8D0e2f4', null, '18084032063', null, null, '2025-03-18 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('84', 'Ryan', 'g0H2j4k6', null, '17568091233', null, null, '2025-03-25 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('85', 'Sandra', 'l2M4n6p8', null, '17892762451', null, null, '2025-04-01 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('86', 'Gary', 'q4R6s8t0', null, '14587789389', null, null, '2025-04-08 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('87', 'Sharon', 'u6V8w0x2', null, '16648194473', null, null, '2025-04-15 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('88', 'Larry', 'y8Z0a2b4', null, '18047005016', null, null, '2025-04-22 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('89', 'Cynthia', 'c0D2e4f6', null, '14911789611', null, null, '2025-04-29 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('90', 'Jeffrey', 'g2H4j6k8', null, '18231781118', null, null, '2025-05-06 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('91', 'Donna', 'l4M6n8p0', null, '14766099482', null, null, '2025-05-13 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('92', 'Frank', 'q6R8s0t2', null, '13953031830', null, null, '2025-05-20 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('93', 'Carol', 'u8V0w2x4', null, '13378765516', null, null, '2025-05-27 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('94', 'Scott', 'y0Z2a4b6', null, '13770417878', null, null, '2025-06-03 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('95', 'Ruth', 'c2D4e6f8', null, '13003652990', null, null, '2025-06-10 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('96', 'Stephen', 'g4H6j8k0', null, '14911898981', null, null, '2025-06-17 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('97', 'Michelle', 'l6M8n0p2', null, '15752187459', null, null, '2025-06-24 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('98', 'Gregory', 'q8R0s2t4', null, '17695832004', null, null, '2025-07-01 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('99', 'Laura', 'u4V6w8x0', null, '19827361280', null, null, '2025-07-08 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('100', 'Raymond', 'y6Z8a0b2', null, '14590837011', null, null, '2025-07-15 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('101', 'Rebecca', 'c8D0e2f4', null, '15626451166', null, null, '2025-07-22 09:30:00', '正常');
INSERT INTO `user_info` VALUES ('102', 'Jerry', 'g0H2j4k6', null, '16673127426', null, null, '2025-07-29 15:45:00', '正常');
INSERT INTO `user_info` VALUES ('103', 'Kathleen', 'l2M4n6p8', null, '15209049253', null, null, '2025-08-05 11:00:00', '正常');
INSERT INTO `user_info` VALUES ('104', 'Dennis', 'q4R6s8t0', null, '15114927346', null, null, '2025-08-12 17:15:00', '正常');
INSERT INTO `user_info` VALUES ('105', 'Sharon', 'u6V8w0x2', null, '17744128032', null, null, '2025-08-19 08:30:00', '正常');
INSERT INTO `user_info` VALUES ('106', 'Walter', 'y8Z0a2b4', null, '18991839274', null, null, '2025-08-26 14:45:00', '正常');
INSERT INTO `user_info` VALUES ('107', 'Amy', 'c0D2e4f6', null, '19842013833', null, null, '2025-09-02 10:00:00', '正常');
INSERT INTO `user_info` VALUES ('108', 'Peter', 'g2H4j6k8', null, '18672911891', null, null, '2025-09-09 16:15:00', '正常');
INSERT INTO `user_info` VALUES ('109', 'Pamela', 'l4M6n8p0', null, '17857891536', null, null, '2024-09-07 09:30:00', '正常');
INSERT INTO `user_work` VALUES ('27', '哈基米哦南北绿豆', '2025-09-10 11:02:12', '5', 'app.media.work5', '21');
INSERT INTO `user_work` VALUES ('28', '咕咕嘎嘎', '2025-09-07 00:11:02', '3', 'app.media.work4', '22');
INSERT INTO `user_work` VALUES ('29', '你抚琵琶奏琴弦', '2025-09-10 00:00:00', '2', 'app.media.work2', '23');
INSERT INTO `user_work` VALUES ('30', '大狗叫', '2025-09-10 00:00:00', '1', 'app.media.work1', '24');
INSERT INTO `user_work` VALUES ('31', '122122', '2025-09-11 00:00:00', '1', 'app.media.tree4', '1');
INSERT INTO `user_work` VALUES ('32', '小花', '2025-09-03 15:53:35', '4', 'app.media.work5', '1');
INSERT INTO `user_work` VALUES ('33', '绿色是最美的颜色', '2025-09-07 15:57:44', '6', 'app.media.work5', '1');
INSERT INTO `user_work` VALUES ('34', 'good', '2025-09-12 15:58:31', '0', 'app.media.work4', '30');
INSERT INTO `user_work` VALUES ('35', 'cute!', '2025-09-02 15:58:42', '3', 'app.media.work2', '31');
INSERT INTO `user_work` VALUES ('36', '不想上班', '2025-09-03 15:59:03', '1', 'app.media.work1', '33');
INSERT INTO `user_work` VALUES ('37', '今日份开心', '2025-09-10 15:59:24', '0', 'app.media.work2', '37');
INSERT INTO `user_work` VALUES ('38', '芜湖起飞', '2025-09-10 15:59:42', '6', 'app.media.work3', '40');
INSERT INTO `user_work` VALUES ('39', 'yesyes', '2025-09-10 16:00:18', '1', 'app.media.work7', '40');
INSERT INTO `user_work` VALUES ('40', '1111', '2025-09-09 16:00:34', '0', 'app.media.work2', '41');
INSERT INTO `user_work` VALUES ('41', '豪德', '2025-09-09 16:01:02', '0', 'app.media.work3', '42');
INSERT INTO `user_work` VALUES ('42', '哇塞', '2025-09-12 16:01:40', '0', 'app.media.work2', '1');
INSERT INTO `user_work` VALUES ('43', 'goodgood', '2025-09-10 16:01:54', '0', 'app.media.work6', '35');
INSERT INTO `user_work` VALUES ('44', 'beautiful', '2025-09-03 16:02:26', '0', 'app.media.work2', '46');
INSERT INTO `user_work` VALUES ('45', '芜~', '2025-09-08 16:02:47', '0', 'app.media.work6', '47');
INSERT INTO `user_work` VALUES ('46', '哦耶哦耶', '2025-09-10 16:03:02', '0', 'app.media.work3', '48');
INSERT INTO `user_work_like` VALUES ('42', '21', '27', '2025-09-10 14:44:58', '1');
INSERT INTO `user_work_like` VALUES ('43', '22', '27', '2025-09-10 14:56:38', '1');
INSERT INTO `user_work_like` VALUES ('44', '22', '28', '2025-09-10 14:56:42', '1');
INSERT INTO `user_work_like` VALUES ('45', '23', '27', '2025-09-10 15:01:39', '1');
INSERT INTO `user_work_like` VALUES ('46', '23', '28', '2025-09-10 15:01:40', '1');
INSERT INTO `user_work_like` VALUES ('47', '23', '29', '2025-09-10 15:02:55', '1');
INSERT INTO `user_work_like` VALUES ('48', '24', '27', '2025-09-10 15:31:52', '1');
INSERT INTO `user_work_like` VALUES ('51', '1', '30', '2025-09-11 17:20:11', '1');
INSERT INTO `user_work_like` VALUES ('52', '1', '27', '2025-09-11 17:20:12', '1');
INSERT INTO `user_work_like` VALUES ('53', '1', '28', '2025-09-11 17:20:14', '1');
INSERT INTO `user_work_like` VALUES ('54', '1', '29', '2025-09-11 17:20:16', '1');
INSERT INTO `user_work_like` VALUES ('56', '1', '31', '2025-09-11 17:20:33', '1');
INSERT INTO `work_manager` VALUES ('18', '27', '未审核', null, '2025-09-10 14:44:54', null);
INSERT INTO `work_manager` VALUES ('19', '28', '已审核', '通过', '2025-09-10 14:56:34', null);
INSERT INTO `work_manager` VALUES ('20', '29', '未审核', null, '2025-09-10 15:02:51', null);
INSERT INTO `work_manager` VALUES ('21', '30', '已审核', '通过', '2025-09-10 15:31:47', null);
INSERT INTO `work_manager` VALUES ('22', '31', '未审核', null, '2025-09-11 17:12:05', null);
INSERT INTO `work_manager` VALUES ('23', '32', '未审核', null, '2025-09-12 16:06:06', null);
INSERT INTO `work_manager` VALUES ('24', '33', '已审核', '驳回', '2025-09-12 16:06:28', '抄袭，未经授权的转载/搬运');
INSERT INTO `work_manager` VALUES ('25', '34', '已审核', '通过', '2025-09-12 16:06:32', '');
INSERT INTO `work_manager` VALUES ('26', '35', '已审核', '驳回', '2025-09-12 16:06:35', '抄袭，未经授权的转载/搬运');
INSERT INTO `work_manager` VALUES ('27', '36', '已审核', '通过', '2025-09-12 16:06:39', null);
INSERT INTO `work_manager` VALUES ('28', '37', '已审核', '通过', '2025-09-12 16:06:42', null);
INSERT INTO `work_manager` VALUES ('29', '38', '未审核', null, '2025-09-12 16:06:46', null);
INSERT INTO `work_manager` VALUES ('30', '39', '未审核', null, '2025-09-12 16:06:48', null);
INSERT INTO `work_manager` VALUES ('31', '40', '未审核', null, '2025-09-12 16:06:51', null);
INSERT INTO `work_manager` VALUES ('32', '41', '已审核', '通过', '2025-09-12 16:06:53', null);
INSERT INTO `work_manager` VALUES ('33', '42', '已审核', '驳回', '2025-09-12 16:06:55', '虚假与诈骗信息');
INSERT INTO `work_manager` VALUES ('34', '43', '已审核', '驳回', '2025-09-12 16:06:57', '虚假与诈骗信息');
INSERT INTO `work_manager` VALUES ('35', '44', '已审核', '通过', '2025-09-12 16:06:59', null);
INSERT INTO `work_manager` VALUES ('36', '45', '已审核', '通过', '2025-09-12 16:07:03', null);
INSERT INTO `work_manager` VALUES ('37', '46', '已审核', '通过', '2025-09-12 16:07:05', null);
