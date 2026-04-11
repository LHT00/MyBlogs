-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS myblogs CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE myblogs;

-- 创建用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码（加密后）',
  `email` VARCHAR(100) NOT NULL COMMENT '邮箱',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 创建文章表
CREATE TABLE IF NOT EXISTS `article` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` VARCHAR(200) NOT NULL COMMENT '文章标题',
  `content` TEXT NOT NULL COMMENT '文章内容',
  `author_id` BIGINT(20) NOT NULL COMMENT '作者ID',
  `created_at` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_author_id` (`author_id`),
  CONSTRAINT `fk_article_author` FOREIGN KEY (`author_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- 插入测试数据
INSERT INTO `user` (`username`, `password`, `email`) VALUES
('admin', '$2a$10$eHf7zN8Q7eW1nA2bB3cC4dE5fF6gG7hH8iI9jJ10kK11lL12mN13oO14pP', 'admin@example.com'),
('user', '$2a$10$eHf7zN8Q7eW1nA2bB3cC4dE5fF6gG7hH8iI9jJ10kK11lL12mN13oO14pP', 'user@example.com');

-- 插入测试文章数据
INSERT INTO `article` (`title`, `content`, `author_id`) VALUES
('Spring Boot入门教程', '这是一篇关于Spring Boot的入门教程...', 1),
('MyBatis-Plus使用指南', '这是一篇关于MyBatis-Plus的使用指南...', 1),
('Spring Security实战', '这是一篇关于Spring Security的实战教程...', 2);