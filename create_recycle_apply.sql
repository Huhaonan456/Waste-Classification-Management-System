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
    `status` VARCHAR(20) DEFAULT 'pending',
    `review_comment` VARCHAR(500),
    `actual_points` INT,
    `create_time` DATETIME,
    `review_time` DATETIME
);