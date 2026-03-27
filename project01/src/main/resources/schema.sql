-- 创建数据库
CREATE DATABASE IF NOT EXISTS inspection_db 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

USE inspection_db;

-- 创建检查申请表
CREATE TABLE IF NOT EXISTS inspection_application (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键 ID',
    application_no VARCHAR(64) NOT NULL COMMENT '申请编号',
    applicant_name VARCHAR(100) COMMENT '申请人姓名',
    contact_info VARCHAR(50) COMMENT '申请人联系方式',
    inspection_type VARCHAR(50) COMMENT '检查类型',
    inspection_item VARCHAR(255) COMMENT '检查项目描述',
    appointment_time DATETIME COMMENT '预约时间',
    status INT DEFAULT 0 COMMENT '申请状态：0-待处理，1-处理中，2-已完成，3-已取消',
    remark VARCHAR(500) COMMENT '备注信息',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_application_no (application_no),
    INDEX idx_status (status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='检查申请表';
