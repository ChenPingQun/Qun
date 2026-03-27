package com._125clark.vip.project01.service.impl;

import com._125clark.vip.project01.dto.InspectionApplicationRequest;
import com._125clark.vip.project01.entity.InspectionApplication;
import com._125clark.vip.project01.repository.InspectionApplicationRepository;
import com._125clark.vip.project01.service.InspectionApplicationService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InspectionApplicationServiceImpl implements InspectionApplicationService {

    private final InspectionApplicationRepository repository;

    public InspectionApplicationServiceImpl(InspectionApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public InspectionApplication saveApplication(InspectionApplicationRequest request) {
        // 检查申请编号是否已存在
        if (repository.existsByApplicationNo(request.getApplicationNo())) {
            throw new RuntimeException("申请编号已存在：" + request.getApplicationNo());
        }

        InspectionApplication application = new InspectionApplication();
        BeanUtils.copyProperties(request, application);
        
        // 设置默认状态为待处理
        application.setStatus(0);

        return repository.save(application);
    }
}
