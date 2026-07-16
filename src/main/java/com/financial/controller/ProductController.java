package com.financial.controller;

import com.financial.entity.FinancialProduct;
import com.financial.entity.Insurance;
import com.financial.entity.Fund;
import com.financial.service.FinancialProductService;
import com.financial.service.InsuranceService;
import com.financial.service.FundService;
import com.financial.common.Result;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final FinancialProductService financialProductService;
    private final InsuranceService insuranceService;
    private final FundService fundService;

    public ProductController(FinancialProductService financialProductService,
                              InsuranceService insuranceService,
                              FundService fundService) {
        this.financialProductService = financialProductService;
        this.insuranceService = insuranceService;
        this.fundService = fundService;
    }

    @GetMapping("/financial")
    public Result<List<FinancialProduct>> listFinancial() {
        return Result.ok(financialProductService.findAll());
    }

    @GetMapping("/insurance")
    public Result<List<Insurance>> listInsurance() {
        return Result.ok(insuranceService.findAll());
    }

    @GetMapping("/fund")
    public Result<List<Fund>> listFund() {
        return Result.ok(fundService.findAll());
    }

    @PostMapping("/financial/purchase")
    public Result<?> purchaseFinancial(@RequestBody Map<String, Object> params) {
        boolean ok = financialProductService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("productId"),
                (Integer) params.getOrDefault("quantity", 1));
        if (ok) return Result.ok("购买成功");
        return Result.badRequest("购买失败，产品不存在或已下架");
    }

    @PostMapping("/insurance/purchase")
    public Result<?> purchaseInsurance(@RequestBody Map<String, Object> params) {
        boolean ok = insuranceService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("insuranceId"));
        if (ok) return Result.ok("购买成功");
        return Result.badRequest("购买失败");
    }

    @PostMapping("/fund/purchase")
    public Result<?> purchaseFund(@RequestBody Map<String, Object> params) {
        boolean ok = fundService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("fundId"),
                (Integer) params.getOrDefault("quantity", 1),
                new BigDecimal(params.get("amount").toString()));
        if (ok) return Result.ok("购买成功");
        return Result.badRequest("购买失败");
    }
}
