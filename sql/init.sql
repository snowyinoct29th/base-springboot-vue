-- 毕设底座初始化SQL
-- 建表 + 基础数据（admin账号 + 基础菜单 + 管理员角色）

SET NAMES utf8mb4;

-- ============================================
-- 用户表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50) NOT NULL UNIQUE,
  `password` VARCHAR(200) NOT NULL,
  `nickname` VARCHAR(50) DEFAULT '',
  `avatar` VARCHAR(500) DEFAULT '',
  `email` VARCHAR(100) DEFAULT '',
  `phone` VARCHAR(20) DEFAULT '',
  `status` TINYINT DEFAULT 1 COMMENT '1正常 0禁用',
  `deleted` TINYINT DEFAULT 0,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 角色表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(50) NOT NULL,
  `code` VARCHAR(50) NOT NULL UNIQUE,
  `remark` VARCHAR(200) DEFAULT '',
  `status` TINYINT DEFAULT 1,
  `deleted` TINYINT DEFAULT 0,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 菜单表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_menu` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `parent_id` BIGINT DEFAULT 0,
  `name` VARCHAR(50) NOT NULL,
  `path` VARCHAR(200) DEFAULT '',
  `component` VARCHAR(200) DEFAULT '',
  `icon` VARCHAR(50) DEFAULT '',
  `sort` INT DEFAULT 0,
  `type` TINYINT DEFAULT 1 COMMENT '0目录 1菜单 2按钮',
  `perm` VARCHAR(100) DEFAULT '',
  `visible` TINYINT DEFAULT 1 COMMENT '1显示 0隐藏',
  `deleted` TINYINT DEFAULT 0,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 用户-角色关联表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_user_role` (
  `user_id` BIGINT NOT NULL,
  `role_id` BIGINT NOT NULL,
  PRIMARY KEY (`user_id`, `role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 角色-菜单关联表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_role_menu` (
  `role_id` BIGINT NOT NULL,
  `menu_id` BIGINT NOT NULL,
  PRIMARY KEY (`role_id`, `menu_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 操作日志表
-- ============================================
CREATE TABLE IF NOT EXISTS `sys_oper_log` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `module` VARCHAR(50) DEFAULT '',
  `action` VARCHAR(100) DEFAULT '',
  `method` VARCHAR(200) DEFAULT '',
  `params` TEXT,
  `ip` VARCHAR(50) DEFAULT '',
  `user_id` BIGINT DEFAULT NULL,
  `username` VARCHAR(50) DEFAULT '',
  `cost_time` BIGINT DEFAULT 0,
  `status` TINYINT DEFAULT 1 COMMENT '1成功 0失败',
  `error_msg` VARCHAR(500) DEFAULT '',
  `deleted` TINYINT DEFAULT 0,
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 初始数据
-- ============================================

-- 管理员账号，密码 admin123（BCrypt加密）
INSERT INTO `sys_user` (`id`, `username`, `password`, `nickname`, `status`) VALUES
(1, 'admin', '$2a$10$kV8xbAPgOxEJHVNimmU6H.3g0ImaTeqHfHoULoWogxYFTT2ONrg8G', '超级管理员', 1),
(2, 'user01', '$2a$10$kV8xbAPgOxEJHVNimmU6H.3g0ImaTeqHfHoULoWogxYFTT2ONrg8G', '测试用户', 1);

-- 角色
INSERT INTO `sys_role` (`id`, `name`, `code`, `remark`) VALUES
(1, '超级管理员', 'admin', '拥有所有权限'),
(2, '普通用户', 'user', '基础权限');

-- 菜单
INSERT INTO `sys_menu` (`id`, `parent_id`, `name`, `path`, `component`, `icon`, `sort`, `type`, `perm`, `visible`) VALUES
-- 系统管理目录
(1, 0, '系统管理', '/system', '', 'Setting', 1, 0, '', 1),
-- 用户管理
(2, 1, '用户管理', '/system/user', 'system/user/index', 'User', 1, 1, 'system:user:list', 1),
-- 角色管理
(3, 1, '角色管理', '/system/role', 'system/role/index', 'UserFilled', 2, 1, 'system:role:list', 1),
-- 菜单管理
(4, 1, '菜单管理', '/system/menu', 'system/menu/index', 'Menu', 3, 1, 'system:menu:list', 1),
-- 操作日志
(5, 1, '操作日志', '/system/log', 'system/log/index', 'Document', 4, 1, 'system:log:list', 1),
-- Dashboard
(6, 0, '仪表盘', '/dashboard', 'dashboard/index', 'DataLine', 0, 1, '', 1),
-- 个人中心
(7, 0, '个人中心', '/profile', 'profile/index', 'User', 99, 1, '', 0);

-- admin拥有所有菜单
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES (1, 1), (2, 2);

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`) VALUES
(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 6), (1, 7),
(2, 6), (2, 7);
