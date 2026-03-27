package com._125clark.vip.project01.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * 检查申请请求 DTO
 */
@Data
public class InspectionApplicationRequest {

    /**
     * 申请编号（必填）
     */
    @NotBlank(message = "申请编号不能为空")
    private String applicationNo;

    /**
     * 申请人姓名
     */
    private String applicantName;

    /**
     * 申请人联系方式
     */
    private String contactInfo;

    /**
     * 检查类型
     */
    private String inspectionType;

    /**
     * 检查项目描述
     */
    private String inspectionItem;

    /**
     * 预约时间
     */
    private LocalDateTime appointmentTime;

    /**
     * 备注信息
     */
    private String remark;
}
