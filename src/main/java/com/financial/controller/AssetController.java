package com.financial.controller;

import com.financial.entity.Asset;
import com.financial.service.AssetService;
import com.financial.common.Result;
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
    public Result<List<Asset>> findByCustomerId(@PathVariable Integer customerId) {
        return Result.ok(assetService.findByCustomerId(customerId));
    }

    @PutMapping("/{assetId}/status")
    public Result<?> updateStatus(@PathVariable Integer assetId, @RequestBody Map<String, String> params) {
        assetService.updateStatus(assetId, params.get("status"));
        return Result.ok("状态更新成功");
    }
}
