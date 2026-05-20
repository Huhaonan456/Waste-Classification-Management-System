CREATE TABLE IF NOT EXISTS `recycle_apply` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `user_id` INT NOT NULL,
    `user_name` VARCHAR(50) NOT NULL,
    `garbage_type` VARCHAR(20) NOT NULL,
    `quantity` INT NOT NULL,
    `expected_points` INT NOT NULL,
    `media_url` VARCHAR(500),
    `media_type` VARCHAR(20),
    `description` VARCHAR(500),
    `status` VARCHAR(20),
    `review_comment` VARCHAR(500),
    `actual_points` INT,
    `create_time` DATETIME,
    `review_time` DATETIME
);

ALTER TABLE `recycle_apply` MODIFY COLUMN `status` VARCHAR(20) DEFAULT '待审核';

INSERT INTO `recycle_apply` (`user_id`, `user_name`, `garbage_type`, `quantity`, `expected_points`, `media_url`, `media_type`, `description`, `status`, `review_comment`, `actual_points`, `create_time`, `review_time`) VALUES
(1, '张三', '瓶子', 6, 18, '/files/recycle/video1.mp4', 'video', '在宿舍楼下投放点投放了6个瓶子', '待审核', NULL, NULL, '2024-01-15 10:30:00', NULL),
(2, '李四', '衣服', 3, 30, '/files/recycle/image1.jpg', 'image', '捐赠3件旧衣服', '通过', '审核通过，给予30积分', 30, '2024-01-14 14:20:00', '2024-01-14 16:00:00'),
(1, '张三', '电池', 5, 25, '/files/recycle/image2.jpg', 'image', '投放5节废旧电池', '拒绝', '图片模糊，无法确认数量', 0, '2024-01-13 09:15:00', '2024-01-13 11:30:00');