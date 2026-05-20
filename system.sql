/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80013
 Source Host           : localhost:3306
 Source Schema         : system

 Target Server Type    : MySQL
 Target Server Version : 80013
 File Encoding         : 65001

 Date: 16/07/2024 16:00:11
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '管理员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', 'admin', '管理员', 'http://localhost:9090/files/download/1721114905635-柴犬.jpeg', 'ADMIN', '18899990011', 'admin2@xm.com');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公告标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '公告内容',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (1, '垃圾分类积分系统正式上线', '垃圾分类积分系统已正式上线运行！正确分类垃圾可获得积分奖励，积分可在积分商城兑换精美礼品。让我们一起为环保贡献力量！', '2026-04-15 09:00:00');
INSERT INTO `notice` VALUES (2, '垃圾分类规则更新', '自即日起，分类成功每次可获得2积分，分类失败将扣除1积分。请各位用户认真学习垃圾分类知识，提高分类准确率！', '2026-04-16 14:30:00');
INSERT INTO `notice` VALUES (3, '积分商城新品上架', '积分商城新增多种环保主题礼品，包括环保袋、绿植盆栽、可降解餐具等。使用积分即可兑换，数量有限，先到先得！', '2026-04-17 10:00:00');

-- ----------------------------
-- Table structure for points_record
-- ----------------------------
DROP TABLE IF EXISTS `points_record`;
CREATE TABLE `points_record`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `points` int(10) NULL DEFAULT NULL COMMENT '积分变化（正数增加，负数减少）',
  `balance` int(10) NULL DEFAULT NULL COMMENT '当前余额',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型（如：签到、答题、兑换等）',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '积分记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for prize
-- ----------------------------
DROP TABLE IF EXISTS `prize`;
CREATE TABLE `prize`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '奖品名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '奖品描述',
  `points` int(10) NULL DEFAULT NULL COMMENT '所需积分',
  `stock` int(10) NULL DEFAULT NULL COMMENT '库存数量',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '奖品图片',
  `status` int(1) NULL DEFAULT NULL COMMENT '状态（0下架，1上架）',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '奖品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for exchange_record
-- ----------------------------
DROP TABLE IF EXISTS `exchange_record`;
CREATE TABLE `exchange_record`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `prize_id` int(10) NULL DEFAULT NULL COMMENT '奖品ID',
  `prize_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '奖品名称',
  `points` int(10) NULL DEFAULT NULL COMMENT '消耗积分',
  `status` int(1) NULL DEFAULT NULL COMMENT '状态（0待审核，1已兑换，2已取消）',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '收货地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '兑换记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for supervision_record
-- ----------------------------
DROP TABLE IF EXISTS `supervision_record`;
CREATE TABLE `supervision_record`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `supervisor_id` int(10) NULL DEFAULT NULL COMMENT '督导员ID',
  `supervisor_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '督导员姓名',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '被督导用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '被督导用户姓名',
  `points` int(10) NULL DEFAULT NULL COMMENT '积分变化（正数增加，负数减少）',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '记录类型（如：分类成功、分类失败、违规等）',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '督导描述/备注',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '督导记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for garbage_weight
-- ----------------------------
DROP TABLE IF EXISTS `garbage_weight`;
CREATE TABLE `garbage_weight`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户姓名',
  `dry_weight` decimal(10,2) NULL DEFAULT NULL COMMENT '干垃圾重量(kg)',
  `wet_weight` decimal(10,2) NULL DEFAULT NULL COMMENT '湿垃圾重量(kg)',
  `recyclable_weight` decimal(10,2) NULL DEFAULT NULL COMMENT '可回收物重量(kg)',
  `total_weight` decimal(10,2) NULL DEFAULT NULL COMMENT '总重量(kg)',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登记时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '垃圾重量登记表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin (普通用户测试数据)
-- ----------------------------
INSERT INTO `admin` VALUES (2, 'user001', '123456', '张三', 'http://localhost:9090/files/download/default.png', 'USER', '13800138001', 'user001@test.com');
INSERT INTO `admin` VALUES (3, 'user002', '123456', '李四', 'http://localhost:9090/files/download/default.png', 'USER', '13800138002', 'user002@test.com');
INSERT INTO `admin` VALUES (4, 'user003', '123456', '王五', 'http://localhost:9090/files/download/default.png', 'USER', '13800138003', 'user003@test.com');
INSERT INTO `admin` VALUES (5, 'user004', '123456', '赵六', 'http://localhost:9090/files/download/default.png', 'USER', '13800138004', 'user004@test.com');
INSERT INTO `admin` VALUES (6, 'user005', '123456', '钱七', 'http://localhost:9090/files/download/default.png', 'USER', '13800138005', 'user005@test.com');

-- ----------------------------
-- Records of points_record (积分记录测试数据)
-- ----------------------------
INSERT INTO `points_record` VALUES (1, 2, '张三', 10, 10, '签到', '每日签到获得积分', '2024-07-16 08:00:00');
INSERT INTO `points_record` VALUES (2, 2, '张三', 2, 12, '分类成功', '垃圾分类成功奖励', '2024-07-16 09:30:00');
INSERT INTO `points_record` VALUES (3, 2, '张三', 2, 14, '分类成功', '垃圾分类成功奖励', '2024-07-16 10:15:00');
INSERT INTO `points_record` VALUES (4, 2, '张三', -1, 13, '分类失败', '垃圾分类失败扣分', '2024-07-16 14:00:00');
INSERT INTO `points_record` VALUES (5, 2, '张三', 10, 23, '签到', '每日签到获得积分', '2024-07-17 08:00:00');
INSERT INTO `points_record` VALUES (6, 2, '张三', 2, 25, '分类成功', '垃圾分类成功奖励', '2024-07-17 09:00:00');

INSERT INTO `points_record` VALUES (7, 3, '李四', 10, 10, '签到', '每日签到获得积分', '2024-07-16 08:30:00');
INSERT INTO `points_record` VALUES (8, 3, '李四', 2, 12, '分类成功', '垃圾分类成功奖励', '2024-07-16 11:00:00');
INSERT INTO `points_record` VALUES (9, 3, '李四', 2, 14, '分类成功', '垃圾分类成功奖励', '2024-07-16 15:30:00');
INSERT INTO `points_record` VALUES (10, 3, '李四', 10, 24, '签到', '每日签到获得积分', '2024-07-17 08:30:00');
INSERT INTO `points_record` VALUES (11, 3, '李四', 2, 26, '分类成功', '垃圾分类成功奖励', '2024-07-17 10:00:00');
INSERT INTO `points_record` VALUES (12, 3, '李四', 2, 28, '分类成功', '垃圾分类成功奖励', '2024-07-17 16:00:00');

INSERT INTO `points_record` VALUES (13, 4, '王五', 10, 10, '签到', '每日签到获得积分', '2024-07-16 09:00:00');
INSERT INTO `points_record` VALUES (14, 4, '王五', -1, 9, '分类失败', '垃圾分类失败扣分', '2024-07-16 10:00:00');
INSERT INTO `points_record` VALUES (15, 4, '王五', 2, 11, '分类成功', '垃圾分类成功奖励', '2024-07-16 12:00:00');
INSERT INTO `points_record` VALUES (16, 4, '王五', -1, 10, '分类失败', '垃圾分类失败扣分', '2024-07-16 13:00:00');
INSERT INTO `points_record` VALUES (17, 4, '王五', 10, 20, '签到', '每日签到获得积分', '2024-07-17 09:00:00');

INSERT INTO `points_record` VALUES (18, 5, '赵六', 10, 10, '签到', '每日签到获得积分', '2024-07-16 07:30:00');
INSERT INTO `points_record` VALUES (19, 5, '赵六', 2, 12, '分类成功', '垃圾分类成功奖励', '2024-07-16 08:30:00');
INSERT INTO `points_record` VALUES (20, 5, '赵六', 2, 14, '分类成功', '垃圾分类成功奖励', '2024-07-16 09:30:00');
INSERT INTO `points_record` VALUES (21, 5, '赵六', 2, 16, '分类成功', '垃圾分类成功奖励', '2024-07-16 10:30:00');
INSERT INTO `points_record` VALUES (22, 5, '赵六', 10, 26, '签到', '每日签到获得积分', '2024-07-17 07:30:00');
INSERT INTO `points_record` VALUES (23, 5, '赵六', 2, 28, '分类成功', '垃圾分类成功奖励', '2024-07-17 08:30:00');
INSERT INTO `points_record` VALUES (24, 5, '赵六', 2, 30, '分类成功', '垃圾分类成功奖励', '2024-07-17 09:30:00');

INSERT INTO `points_record` VALUES (25, 6, '钱七', 10, 10, '签到', '每日签到获得积分', '2024-07-16 10:00:00');
INSERT INTO `points_record` VALUES (26, 6, '钱七', -1, 9, '分类失败', '垃圾分类失败扣分', '2024-07-16 11:00:00');
INSERT INTO `points_record` VALUES (27, 6, '钱七', -1, 8, '分类失败', '垃圾分类失败扣分', '2024-07-16 12:00:00');
INSERT INTO `points_record` VALUES (28, 6, '钱七', -1, 7, '分类失败', '垃圾分类失败扣分', '2024-07-16 13:00:00');
INSERT INTO `points_record` VALUES (29, 6, '钱七', 10, 17, '签到', '每日签到获得积分', '2024-07-17 10:00:00');

-- ----------------------------
-- Records of prize (奖品测试数据)
-- ----------------------------
INSERT INTO `prize` VALUES (1, '环保购物袋', '可重复使用的环保购物袋，绿色环保', 50, 100, 'http://localhost:9090/files/download/bag.png', 1, '2024-07-16 00:00:00');
INSERT INTO `prize` VALUES (2, '垃圾分类指南手册', '详细的垃圾分类指南，图文并茂', 30, 50, 'http://localhost:9090/files/download/book.png', 1, '2024-07-16 00:00:00');
INSERT INTO `prize` VALUES (3, '绿植盆栽', '可爱的多肉植物，美化环境', 100, 30, 'http://localhost:9090/files/download/plant.png', 1, '2024-07-16 00:00:00');
INSERT INTO `prize` VALUES (4, '保温杯', '高品质保温杯，保冷保热', 200, 20, 'http://localhost:9090/files/download/cup.png', 1, '2024-07-16 00:00:00');
INSERT INTO `prize` VALUES (5, '智能手环', '运动健康智能手环', 500, 10, 'http://localhost:9090/files/download/watch.png', 1, '2024-07-16 00:00:00');

-- ----------------------------
-- Records of supervision_record (督导记录测试数据)
-- ----------------------------
INSERT INTO `supervision_record` VALUES (1, 1, '管理员', 2, '张三', 2, '分类成功', '用户张三正确分类干垃圾，奖励2分', '2024-07-16 09:30:00');
INSERT INTO `supervision_record` VALUES (2, 1, '管理员', 2, '张三', 2, '分类成功', '用户张三正确分类湿垃圾，奖励2分', '2024-07-16 10:15:00');
INSERT INTO `supervision_record` VALUES (3, 1, '管理员', 2, '张三', -1, '分类失败', '用户张三分类错误，扣1分', '2024-07-16 14:00:00');
INSERT INTO `supervision_record` VALUES (4, 1, '管理员', 2, '张三', 2, '分类成功', '用户张三正确分类可回收物，奖励2分', '2024-07-17 09:00:00');

INSERT INTO `supervision_record` VALUES (5, 1, '管理员', 3, '李四', 2, '分类成功', '用户李四正确分类干垃圾，奖励2分', '2024-07-16 11:00:00');
INSERT INTO `supervision_record` VALUES (6, 1, '管理员', 3, '李四', 2, '分类成功', '用户李四正确分类湿垃圾，奖励2分', '2024-07-16 15:30:00');
INSERT INTO `supervision_record` VALUES (7, 1, '管理员', 3, '李四', 2, '分类成功', '用户李四正确分类可回收物，奖励2分', '2024-07-17 10:00:00');
INSERT INTO `supervision_record` VALUES (8, 1, '管理员', 3, '李四', 2, '分类成功', '用户李四正确分类干垃圾，奖励2分', '2024-07-17 16:00:00');

INSERT INTO `supervision_record` VALUES (9, 1, '管理员', 4, '王五', -1, '分类失败', '用户王五分类错误，扣1分', '2024-07-16 10:00:00');
INSERT INTO `supervision_record` VALUES (10, 1, '管理员', 4, '王五', 2, '分类成功', '用户王五正确分类湿垃圾，奖励2分', '2024-07-16 12:00:00');
INSERT INTO `supervision_record` VALUES (11, 1, '管理员', 4, '王五', -1, '分类失败', '用户王五分类错误，扣1分', '2024-07-16 13:00:00');

INSERT INTO `supervision_record` VALUES (12, 1, '管理员', 5, '赵六', 2, '分类成功', '用户赵六正确分类干垃圾，奖励2分', '2024-07-16 08:30:00');
INSERT INTO `supervision_record` VALUES (13, 1, '管理员', 5, '赵六', 2, '分类成功', '用户赵六正确分类湿垃圾，奖励2分', '2024-07-16 09:30:00');
INSERT INTO `supervision_record` VALUES (14, 1, '管理员', 5, '赵六', 2, '分类成功', '用户赵六正确分类可回收物，奖励2分', '2024-07-16 10:30:00');
INSERT INTO `supervision_record` VALUES (15, 1, '管理员', 5, '赵六', 2, '分类成功', '用户赵六正确分类干垃圾，奖励2分', '2024-07-17 08:30:00');
INSERT INTO `supervision_record` VALUES (16, 1, '管理员', 5, '赵六', 2, '分类成功', '用户赵六正确分类湿垃圾，奖励2分', '2024-07-17 09:30:00');

INSERT INTO `supervision_record` VALUES (17, 1, '管理员', 6, '钱七', -1, '分类失败', '用户钱七分类错误，扣1分', '2024-07-16 11:00:00');
INSERT INTO `supervision_record` VALUES (18, 1, '管理员', 6, '钱七', -1, '分类失败', '用户钱七分类错误，扣1分', '2024-07-16 12:00:00');
INSERT INTO `supervision_record` VALUES (19, 1, '管理员', 6, '钱七', -1, '分类失败', '用户钱七分类错误，扣1分', '2024-07-16 13:00:00');

-- ----------------------------
-- Records of garbage_weight (垃圾重量测试数据)
-- ----------------------------
INSERT INTO `garbage_weight` VALUES (1, 2, '张三', 5.50, 3.20, 2.00, 10.70, '2024-07-16 08:00:00');
INSERT INTO `garbage_weight` VALUES (2, 2, '张三', 4.00, 2.80, 1.50, 8.30, '2024-07-17 08:00:00');
INSERT INTO `garbage_weight` VALUES (3, 3, '李四', 6.00, 4.50, 3.00, 13.50, '2024-07-16 09:00:00');
INSERT INTO `garbage_weight` VALUES (4, 3, '李四', 5.00, 3.80, 2.50, 11.30, '2024-07-17 09:00:00');
INSERT INTO `garbage_weight` VALUES (5, 4, '王五', 3.00, 2.00, 1.00, 6.00, '2024-07-16 10:00:00');
INSERT INTO `garbage_weight` VALUES (6, 5, '赵六', 7.00, 5.00, 3.50, 15.50, '2024-07-16 07:30:00');
INSERT INTO `garbage_weight` VALUES (7, 5, '赵六', 6.50, 4.20, 3.00, 13.70, '2024-07-17 07:30:00');
INSERT INTO `garbage_weight` VALUES (8, 6, '钱七', 2.00, 1.50, 0.50, 4.00, '2024-07-16 10:00:00');

-- ----------------------------
-- Table structure for garbage_knowledge (垃圾分类科普)
-- ----------------------------
DROP TABLE IF EXISTS `garbage_knowledge`;
CREATE TABLE `garbage_knowledge`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '内容',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图片',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '垃圾分类科普表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of garbage_knowledge
-- ----------------------------
INSERT INTO `garbage_knowledge` VALUES (1, '什么是垃圾分类', '垃圾分类，是指按一定规定或标准将垃圾分类储存、分类投放和分类搬运，从而转变成公共资源的一系列活动的总称。分类的目的是提高垃圾的资源价值和经济价值，力争物尽其用。', 'http://localhost:9090/files/download/knowledge1.jpg', '2024-07-16 00:00:00');
INSERT INTO `garbage_knowledge` VALUES (2, '垃圾分类的好处', '垃圾分类的好处是显而易见的。垃圾分类后被送到工厂而不是填埋场，既省下了土地，又避免了填埋或焚烧所产生的污染，还可以变废为宝。', 'http://localhost:9090/files/download/knowledge2.jpg', '2024-07-16 00:00:00');

-- ----------------------------
-- Table structure for garbage_guide (垃圾分类引导)
-- ----------------------------
DROP TABLE IF EXISTS `garbage_guide`;
CREATE TABLE `garbage_guide`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '垃圾名称',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '垃圾类型',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '说明',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '垃圾分类引导表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of garbage_guide
-- ----------------------------
INSERT INTO `garbage_guide` VALUES (1, '果皮', '湿垃圾', '果皮是湿垃圾，包括苹果皮、香蕉皮、西瓜皮等。', '2024-07-16 00:00:00');
INSERT INTO `garbage_guide` VALUES (2, '塑料瓶', '可回收物', '塑料瓶是可回收物，清洁后请压扁投放。', '2024-07-16 00:00:00');
INSERT INTO `garbage_guide` VALUES (3, '电池', '有害垃圾', '电池是有害垃圾，包括纽扣电池、充电电池、手机电池等。', '2024-07-16 00:00:00');
INSERT INTO `garbage_guide` VALUES (4, '碎玻璃', '干垃圾', '碎玻璃是干垃圾，需要包裹后投放。', '2024-07-16 00:00:00');

-- ----------------------------
-- Table structure for feedback (用户反馈)
-- ----------------------------
DROP TABLE IF EXISTS `feedback`;
CREATE TABLE `feedback`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` int(10) NULL DEFAULT NULL COMMENT '用户ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '反馈内容',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'pending' COMMENT '状态(pending:待处理, resolved:已处理)',
  `reply` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回复内容',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  `reply_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回复时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户反馈表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for garbage_station (垃圾投放点)
-- ----------------------------
DROP TABLE IF EXISTS `garbage_station`;
CREATE TABLE `garbage_station`  (
  `id` int(10) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '站点名称',
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `latitude` decimal(12, 8) NULL DEFAULT NULL COMMENT '纬度',
  `longitude` decimal(12, 8) NULL DEFAULT NULL COMMENT '经度',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '站点类型',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '垃圾投放点表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of garbage_station
-- ----------------------------
INSERT INTO `garbage_station` VALUES (1, '中心广场投放点', '市中心广场北侧', 31.2304, 121.4737, '综合投放', '24小时开放，设有可回收物、有害垃圾、湿垃圾、干垃圾四类投放箱', '2024-07-16 00:00:00');
INSERT INTO `garbage_station` VALUES (2, '科技园投放点', '科技园A区东门', 31.2397, 121.4998, '综合投放', '工作日7:00-21:00开放', '2024-07-16 00:00:00');
INSERT INTO `garbage_station` VALUES (3, '居民区投放点', '幸福小区南门', 31.2256, 121.4689, '综合投放', '设有智能分类设备', '2024-07-16 00:00:00');
INSERT INTO `garbage_station` VALUES (4, '商业区投放点', '商业街中段', 31.2320, 121.4850, '可回收物', '专门回收各类可回收物品', '2024-07-16 00:00:00');
INSERT INTO `garbage_station` VALUES (5, '学校投放点', '第一中学西门', 31.2410, 121.4780, '综合投放', '学生垃圾分类教育示范点', '2024-07-16 00:00:00');

SET FOREIGN_KEY_CHECKS = 1;
