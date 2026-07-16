/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
        // 这个地方的逻辑有点复杂，需要仔细理解
 */

package com.financial.controller;

import com.financial.entity.*;
import com.financial.mapper.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/admin")
// 控制器类：处理Admin相关的 HTTP 请求
public class AdminController {
    private static final String ADMIN_PASSWORD = "admin123";
    // ConcurrentHashMap<>方法

    private static final Map<String, Long> TOKEN_STORE = new ConcurrentHashMap<>();

    private final CustomerMapper customerMapper;
    private final FinancialProductMapper financialProductMapper;
    private final InsuranceMapper insuranceMapper;
    private final FundMapper fundMapper;
    private final BankCardMapper bankCardMapper;
    private final AssetMapper assetMapper;

    public AdminController(CustomerMapper cm, FinancialProductMapper fpm,
                           InsuranceMapper im, FundMapper fm,
                           BankCardMapper bcm, AssetMapper am) {
        this.customerMapper = cm;
        this.financialProductMapper = fpm;
        this.insuranceMapper = im;
        this.fundMapper = fm;
        this.bankCardMapper = bcm;
        this.assetMapper = am;
    }

    // checkToken方法

    private boolean checkToken(String token) {
        if (token == null) return false;
        Long expire = TOKEN_STORE.get(token);
        return expire != null && expire > System.currentTimeMillis();
    }

    @PostMapping("/login")
    // 用户登录验证

    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String pwd = body.get("password");
        if (pwd == null || pwd.length() < 6) {
            return ResponseEntity.status(401).body(Map.of("message", "密码格式无效"));
        }
        if (ADMIN_PASSWORD.equals(pwd)) {
            String token = UUID.randomUUID().toString();
            TOKEN_STORE.put(token, System.currentTimeMillis() + 3600000);
            TOKEN_STORE.values().removeIf(v -> v <= System.currentTimeMillis());
            return ResponseEntity.ok(Map.of("message", "验证通过", "token", token));
        }
        return ResponseEntity.status(401).body(Map.of("message", "管理员密码错误"));
    }

    @PostMapping("/verify")
    // verify方法

    public ResponseEntity<?> verify(@RequestBody Map<String, String> body) {
        if (checkToken(body.get("token"))) {
            return ResponseEntity.ok(Map.of("message", "有效"));
        }
        return ResponseEntity.status(401).body(Map.of("message", "会话已过期，请重新登录"));
    }

    @GetMapping("/users")
    // listUsers方法

    public ResponseEntity<?> listUsers(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        return ResponseEntity.ok(customerMapper.findAll());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id,
                                        @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        assetMapper.deleteByCustomerId(id);
        bankCardMapper.deleteByCustomerId(id);
        customerMapper.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "已删除"));
    }

    @PutMapping("/financial/{id}/status")
    public ResponseEntity<?> updateFinancialStatus(@PathVariable Integer id,
                                                    @RequestBody Map<String, String> body,
                                                    @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        financialProductMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PutMapping("/insurance/{id}/status")
    public ResponseEntity<?> updateInsuranceStatus(@PathVariable Integer id,
                                                    @RequestBody Map<String, String> body,
                                                    @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        insuranceMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PutMapping("/fund/{id}/status")
    public ResponseEntity<?> updateFundStatus(@PathVariable Integer id,
                                               @RequestBody Map<String, String> body,
                                               @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        fundMapper.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(Map.of("message", "ok"));
    }

    @PostMapping("/financial/add")
    public ResponseEntity<?> addFinancial(@RequestBody FinancialProduct p,
                                          @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        financialProductMapper.insert(p);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", p.getProductId()));
    }

    @PostMapping("/insurance/add")
    public ResponseEntity<?> addInsurance(@RequestBody Insurance i,
                                          @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        insuranceMapper.insert(i);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", i.getInsuranceId()));
    }

    @PostMapping("/fund/add")
    public ResponseEntity<?> addFund(@RequestBody Fund f,
                                     @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return ResponseEntity.status(401).body(Map.of("message", "未授权访问"));
        fundMapper.insert(f);
        return ResponseEntity.ok(Map.of("message", "添加成功", "id", f.getFundId()));
    }
}
