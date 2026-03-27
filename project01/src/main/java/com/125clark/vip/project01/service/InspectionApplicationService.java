package com._125clark.vip.project01.service;

import com._125clark.vip.project01.dto.InspectionApplicationRequest;
import com._125clark.vip.project01.entity.InspectionApplication;

/**
 * 检查申请服务接口
 */
public interface InspectionApplicationService {

    /**
     * 保存检查申请
     * @param request 申请信息
     * @return 保存后的申请实体
     */
    InspectionApplication saveApplication(InspectionApplicationRequest request);
}
