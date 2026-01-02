-- 软著服务平台 - 软著表
-- 执行环境：MySQL 5.7/8.0

DROP TABLE IF EXISTS `cp_software_copyright`;
CREATE TABLE `cp_software_copyright`
(
    `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title` varchar(200) NOT NULL COMMENT '软著名称',
    `keywords` varchar(500) DEFAULT NULL COMMENT '关键词（逗号分隔）',
    `reg_no` varchar(100) DEFAULT NULL COMMENT '登记号/受理号',
    `owner_user_id` bigint(20) NOT NULL COMMENT '归属用户ID（sys_user.user_id）',
    `status` char(1) NOT NULL DEFAULT '0' COMMENT '状态（0待处理 1已完成）',
    `description` text DEFAULT NULL COMMENT '描述',
    `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    `remark` varchar(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    KEY `idx_owner_user_id` (`owner_user_id`),
    KEY `idx_create_time` (`create_time`),
    KEY `idx_title` (`title`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='软著信息表';

