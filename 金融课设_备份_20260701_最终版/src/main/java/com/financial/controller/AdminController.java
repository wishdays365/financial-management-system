package com.financial.controller;

import com.financial.entity.*;
import com.financial.mapper.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final CustomerMapper customerMapper;
    private final FinancialProductMapper financialProductMapper;
    private final InsuranceMapper insuranceMapper;
    private final FundMapper fundMapper;

    public AdminController(CustomerMapper cm, FinancialProductMapper fpm,
                           InsuranceMapper im, FundMapper fm) {
        this.customerMapper = cm;
        this.financialProductMapper = fpm;
        this.insuranceMapper = im;
        this.fundMapper = fm;
    }

    @GetMapping("/users")
    public List<Customer> listUsers() {
        return customerMapper.findAll();
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        customerMapper.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "已删除"));
    }

    @PutMapping("/financial/{id}/status")
    public ResponseEntity<?> updateFinancialStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        financialProductMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PutMapping("/insurance/{id}/status")
    public ResponseEntity<?> updateInsuranceStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        insuranceMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PutMapping("/fund/{id}/status")
    public ResponseEntity<?> updateFundStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        fundMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PostMapping("/financial/add")
    public ResponseEntity<?> addFinancial(@RequestBody FinancialProduct p) {
        financialProductMapper.insert(p);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", p.getProductId()));
    }

    @PostMapping("/insurance/add")
    public ResponseEntity<?> addInsurance(@RequestBody Insurance i) {
        insuranceMapper.insert(i);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", i.getInsuranceId()));
    }

    @PostMapping("/fund/add")
    public ResponseEntity<?> addFund(@RequestBody Fund f) {
        fundMapper.insert(f);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", f.getFundId()));
    }
}
