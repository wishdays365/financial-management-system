/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
 */

package com.financial.controller;

import com.financial.entity.Asset;
import com.financial.service.AssetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asset")
// 控制器类：处理Asset相关的 HTTP 请求
public class AssetController {
    private final AssetService assetService;

    // AssetController方法

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping("/list/{customerId}")
    // findByCustomerId方法

    public List<Asset> findByCustomerId(@PathVariable Integer customerId) {
        return assetService.findByCustomerId(customerId);
    }

    @PutMapping("/{assetId}/status")
    // updateStatus方法

    public ResponseEntity<?> updateStatus(@PathVariable Integer assetId, @RequestBody Map<String, String> params) {
        assetService.updateStatus(assetId, params.get("status"));
        return ResponseEntity.ok(Map.of("message", "状态更新成功"));
    }
}
