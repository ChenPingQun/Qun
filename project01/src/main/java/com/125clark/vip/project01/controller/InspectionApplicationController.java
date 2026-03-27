package com._125clark.vip.project01.controller;

import com._125clark.vip.project01.dto.ApiResponse;
import com._125clark.vip.project01.dto.InspectionApplicationRequest;
import com._125clark.vip.project01.entity.InspectionApplication;
import com._125clark.vip.project01.service.InspectionApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 检查申请控制器
 * 用于接收第三方系统推送的检查申请信息
 */
@RestController
@RequestMapping("/api/inspection")
public class InspectionApplicationController {

    private final InspectionApplicationService service;

    public InspectionApplicationController(InspectionApplicationService service) {
        this.service = service;
    }

    /**
     * 接收第三方系统推送的检查申请信息
     * POST /api/inspection/application
     * 
     * @param request 检查申请信息
     * @return 响应结果
     */
    @PostMapping("/application")
    public ResponseEntity<ApiResponse<InspectionApplication>> receiveApplication(
            @RequestBody @Validated InspectionApplicationRequest request) {
        
        try {
            InspectionApplication application = service.saveApplication(request);
            return ResponseEntity.ok(ApiResponse.success(application));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(400, e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(ApiResponse.error("系统异常：" + e.getMessage()));
        }
    }

    /**
     * 健康检查接口
     * GET /api/inspection/health
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("服务运行正常"));
    }
}
