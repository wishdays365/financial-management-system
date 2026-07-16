package com.financial.controller;

import com.financial.entity.Asset;
import com.financial.service.AssetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/asset")
public class AssetController {
    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping("/list/{customerId}")
    public List<Asset> findByCustomerId(@PathVariable Integer customerId) {
        return assetService.findByCustomerId(customerId);
    }

    @PutMapping("/{assetId}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Integer assetId, @RequestBody Map<String, String> params) {
        assetService.updateStatus(assetId, params.get("status"));
        return ResponseEntity.ok(Map.of("message", "状态更新成功"));
    }
}
