-- 创建数据库
CREATE DATABASE IF NOT EXISTS volunteer_service DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE volunteer_service;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码',
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `phone` VARCHAR(20) COMMENT '手机号',
  `email` VARCHAR(100) COMMENT '邮箱',
  `id_card` VARCHAR(20) COMMENT '身份证号',
  `gender` VARCHAR(10) COMMENT '性别',
  `avatar` VARCHAR(255) COMMENT '头像',
  `role` VARCHAR(20) NOT NULL DEFAULT 'volunteer' COMMENT '角色：admin-管理员，volunteer-志愿者',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` INT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 志愿活动表
CREATE TABLE IF NOT EXISTS `activity` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `title` VARCHAR(100) NOT NULL COMMENT '活动标题',
  `description` TEXT COMMENT '活动描述',
  `location` VARCHAR(200) COMMENT '活动地点',
  `image` VARCHAR(255) COMMENT '活动图片',
  `start_time` DATETIME COMMENT '开始时间',
  `end_time` DATETIME COMMENT '结束时间',
  `max_participants` INT DEFAULT 0 COMMENT '最大参与人数',
  `current_participants` INT DEFAULT 0 COMMENT '当前参与人数',
  `status` VARCHAR(20) DEFAULT 'recruiting' COMMENT '状态：recruiting-招募中，ongoing-进行中，completed-已完成',
  `hours` DOUBLE DEFAULT 0 COMMENT '志愿时长（小时）',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` INT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='志愿活动表';

-- 活动报名表
CREATE TABLE IF NOT EXISTS `registration` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `activity_id` BIGINT NOT NULL COMMENT '活动ID',
  `status` VARCHAR(20) DEFAULT 'pending' COMMENT '状态：pending-待审核，approved-已通过，rejected-已拒绝',
  `remark` VARCHAR(500) COMMENT '备注',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` INT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_activity_id` (`activity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动报名表';

-- 签到表
CREATE TABLE IF NOT EXISTS `check_in` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '签到ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `activity_id` BIGINT NOT NULL COMMENT '活动ID',
  `check_in_time` DATETIME COMMENT '签到时间',
  `status` VARCHAR(20) DEFAULT 'checked' COMMENT '状态：checked-已签到',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` INT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_activity_id` (`activity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='签到表';

-- 公告表
CREATE TABLE IF NOT EXISTS `announcement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `title` VARCHAR(100) NOT NULL COMMENT '公告标题',
  `content` TEXT COMMENT '公告内容',
  `type` VARCHAR(20) DEFAULT 'normal' COMMENT '类型：normal-普通，important-重要',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` INT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 插入管理员账号（密码：admin123，MD5加密）
-- 使用 INSERT IGNORE 避免重复插入错误
INSERT IGNORE INTO `user` (`username`, `password`, `name`, `phone`, `email`, `gender`, `role`) 
VALUES ('admin', '0192023a7bbd73250516f069df18b500', '系统管理员', '13800138000', 'admin@volunteer.com', '男', 'admin');

-- 插入示例志愿者账号
INSERT IGNORE INTO `user` (`username`, `password`, `name`, `phone`, `email`, `id_card`, `gender`, `role`) VALUES
('zhangsan', 'e10adc3949ba59abbe56e057f20f883e', '张三', '13800138001', 'zhangsan@example.com', '340101199001011234', '男', 'volunteer'),
('lisi', 'e10adc3949ba59abbe56e057f20f883e', '李四', '13800138002', 'lisi@example.com', '340101199002021234', '女', 'volunteer'),
('wangwu', 'e10adc3949ba59abbe56e057f20f883e', '王五', '13800138003', 'wangwu@example.com', '340101199003031234', '男', 'volunteer'),
('zhaoliu', 'e10adc3949ba59abbe56e057f20f883e', '赵六', '13800138004', 'zhaoliu@example.com', '340101199004041234', '女', 'volunteer');

-- 插入示例活动
INSERT IGNORE INTO `activity` (`title`, `description`, `location`, `start_time`, `end_time`, `max_participants`, `current_participants`, `status`, `hours`) VALUES
('社区环境清洁志愿活动', '组织志愿者对社区公共区域进行清洁，包括清理垃圾、清除小广告等，营造整洁优美的社区环境。', '阳光社区', '2025-12-05 09:00:00', '2025-12-05 12:00:00', 30, 8, 'recruiting', 3.0),
('关爱空巢老人志愿服务', '为社区空巢老人提供陪伴、聊天、打扫卫生等服务，让老人感受到社会的温暖和关怀。', '幸福养老院', '2025-12-08 14:00:00', '2025-12-08 17:00:00', 20, 5, 'recruiting', 3.0),
('图书馆义务整理活动', '协助图书馆工作人员整理图书、上架、维护阅览秩序，为读者提供更好的阅读环境。', '市图书馆', '2025-12-10 09:00:00', '2025-12-10 17:00:00', 15, 10, 'recruiting', 8.0),
('交通文明劝导志愿活动', '在主要路口协助交警维护交通秩序，劝导行人和非机动车遵守交通规则，提升市民文明出行意识。', '市中心十字路口', '2025-12-12 07:30:00', '2025-12-12 09:30:00', 25, 12, 'recruiting', 2.0),
('儿童阅读推广活动', '为社区儿童开展阅读推广活动，讲故事、组织读书会，培养儿童的阅读兴趣和习惯。', '少儿图书馆', '2025-12-15 15:00:00', '2025-12-15 17:00:00', 10, 6, 'recruiting', 2.0),
('环保宣传进校园', '走进中小学校园，开展环保知识宣传，组织环保主题活动，提高学生的环保意识。', '实验小学', '2025-12-18 14:00:00', '2025-12-18 16:00:00', 20, 8, 'recruiting', 2.0),
('义务献血宣传活动', '在献血站协助工作人员进行献血知识宣传，引导市民参与无偿献血，传递爱心。', '市中心血站', '2025-12-20 08:00:00', '2025-12-20 18:00:00', 12, 4, 'recruiting', 10.0),
('敬老院文艺演出', '组织志愿者到敬老院为老人表演文艺节目，陪老人聊天，为老人带去欢乐。', '夕阳红敬老院', '2025-12-22 14:00:00', '2025-12-22 16:30:00', 30, 15, 'recruiting', 2.5);

-- 插入示例公告
INSERT IGNORE INTO `announcement` (`title`, `content`, `type`) VALUES
('志愿服务平台正式上线', '欢迎使用志愿服务管理平台！本平台致力于为志愿者和志愿服务组织搭建便捷的沟通桥梁，让志愿服务更加高效、规范。', 'important'),
('关于规范志愿活动报名流程的通知', '为了更好地组织志愿活动，请各位志愿者在报名时认真阅读活动详情，确保能够按时参加。如有特殊情况无法参加，请提前取消报名。', 'normal'),
('12月志愿活动预告', '12月我们将开展多项志愿服务活动，包括社区清洁、关爱老人、图书整理等。欢迎广大志愿者积极报名参与！', 'normal'),
('志愿服务时长统计说明', '志愿服务时长将根据活动签到记录自动统计，志愿者可在个人中心查看累计服务时长和参与活动次数。达到一定时长可申请志愿服务证书。', 'important'),
('优秀志愿者评选活动启动', '为表彰在志愿服务中表现突出的志愿者，我们将开展年度优秀志愿者评选活动。评选标准包括服务时长、服务质量等多个维度。', 'important');

-- 插入示例报名记录
INSERT IGNORE INTO `registration` (`user_id`, `activity_id`, `status`) VALUES
(2, 1, 'approved'),
(2, 2, 'approved'),
(3, 1, 'approved'),
(3, 3, 'approved'),
(4, 2, 'approved'),
(4, 4, 'approved'),
(5, 1, 'approved'),
(5, 5, 'approved');

-- 插入示例签到记录
INSERT IGNORE INTO `check_in` (`user_id`, `activity_id`, `check_in_time`, `status`) VALUES
(2, 1, '2025-11-20 09:05:00', 'checked'),
(3, 1, '2025-11-20 09:10:00', 'checked'),
(5, 1, '2025-11-20 09:08:00', 'checked'),
(2, 2, '2025-11-22 14:05:00', 'checked'),
(4, 2, '2025-11-22 14:10:00', 'checked');
