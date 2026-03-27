package com._125clark.vip.project01.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 检查申请实体类
 */
@Entity
@Table(name = "inspection_application")
@Data
public class InspectionApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 申请编号
     */
    @Column(name = "application_no", length = 64, nullable = false)
    private String applicationNo;

    /**
     * 申请人姓名
     */
    @Column(name = "applicant_name", length = 100)
    private String applicantName;

    /**
     * 申请人联系方式
     */
    @Column(name = "contact_info", length = 50)
    private String contactInfo;

    /**
     * 检查类型
     */
    @Column(name = "inspection_type", length = 50)
    private String inspectionType;

    /**
     * 检查项目描述
     */
    @Column(name = "inspection_item", length = 255)
    private String inspectionItem;

    /**
     * 预约时间
     */
    @Column(name = "appointment_time")
    private LocalDateTime appointmentTime;

    /**
     * 申请状态：0-待处理，1-处理中，2-已完成，3-已取消
     */
    @Column(name = "status")
    private Integer status = 0;

    /**
     * 备注信息
     */
    @Column(name = "remark", length = 500)
    private String remark;

    /**
     * 创建时间
     */
    @Column(name = "create_time", updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}
