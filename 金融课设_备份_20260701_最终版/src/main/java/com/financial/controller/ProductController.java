package com.financial.controller;

import com.financial.entity.FinancialProduct;
import com.financial.entity.Insurance;
import com.financial.entity.Fund;
import com.financial.service.FinancialProductService;
import com.financial.service.InsuranceService;
import com.financial.service.FundService;
import org.springframework.http.ResponseEntity;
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

    public ProductController(FinancialProductService fps, InsuranceService is, FundService fs) {
        this.financialProductService = fps;
        this.insuranceService = is;
        this.fundService = fs;
    }

    @GetMapping("/financial")
    public List<FinancialProduct> listFinancial() {
        return financialProductService.findAll();
    }

    @GetMapping("/insurance")
    public List<Insurance> listInsurance() {
        return insuranceService.findAll();
    }

    @GetMapping("/fund")
    public List<Fund> listFund() {
        return fundService.findAll();
    }

    @PostMapping("/financial/purchase")
    public ResponseEntity<?> purchaseFinancial(@RequestBody Map<String, Object> params) {
        boolean ok = financialProductService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("productId"),
                (Integer) params.getOrDefault("quantity", 1));
        if (ok) return ResponseEntity.ok(Map.of("message", "购买成功"));
        return ResponseEntity.badRequest().body(Map.of("message", "购买失败，产品不存在或已下架"));
    }

    @PostMapping("/insurance/purchase")
    public ResponseEntity<?> purchaseInsurance(@RequestBody Map<String, Object> params) {
        boolean ok = insuranceService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("insuranceId"));
        if (ok) return ResponseEntity.ok(Map.of("message", "购买成功"));
        return ResponseEntity.badRequest().body(Map.of("message", "购买失败"));
    }

    @PostMapping("/fund/purchase")
    public ResponseEntity<?> purchaseFund(@RequestBody Map<String, Object> params) {
        boolean ok = fundService.purchase(
                (Integer) params.get("customerId"),
                (Integer) params.get("fundId"),
                (Integer) params.getOrDefault("quantity", 1),
                new BigDecimal(params.get("amount").toString()));
        if (ok) return ResponseEntity.ok(Map.of("message", "购买成功"));
        return ResponseEntity.badRequest().body(Map.of("message", "购买失败"));
    }
}
