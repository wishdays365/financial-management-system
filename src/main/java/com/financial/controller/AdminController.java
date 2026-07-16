package com.financial.controller;

import com.financial.common.Result;
import com.financial.entity.*;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.BankCardMapper;
import com.financial.service.CustomerService;
import com.financial.service.FinancialProductService;
import com.financial.service.FundService;
import com.financial.service.InsuranceService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    /** 管理员密码，从配置文件注入，默认值仅用于开发环境 */
    @Value("${admin.password:admin123}")
    private String adminPassword;

    /** 内存 Token 存储，过期自动清理 */
    private static final Map<String, Long> TOKEN_STORE = new ConcurrentHashMap<>();
    private static final long TOKEN_EXPIRE_MS = 3600000;

    private final CustomerService customerService;
    private final FinancialProductService financialProductService;
    private final InsuranceService insuranceService;
    private final FundService fundService;
    private final BankCardMapper bankCardMapper;
    private final AssetMapper assetMapper;

    public AdminController(CustomerService customerService,
                           FinancialProductService financialProductService,
                           InsuranceService insuranceService,
                           FundService fundService,
                           BankCardMapper bankCardMapper,
                           AssetMapper assetMapper) {
        this.customerService = customerService;
        this.financialProductService = financialProductService;
        this.insuranceService = insuranceService;
        this.fundService = fundService;
        this.bankCardMapper = bankCardMapper;
        this.assetMapper = assetMapper;
    }

    /** 验证管理后台请求是否携带有效 Token */
    private boolean checkToken(String token) {
        if (token == null) return false;
        Long expire = TOKEN_STORE.get(token);
        return expire != null && expire > System.currentTimeMillis();
    }

    /** 管理员登录 — 返回 Token */
    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> body) {
        String pwd = body.get("password");
        if (pwd == null || pwd.length() < 6) {
            return Result.badRequest("密码格式无效");
        }
        if (adminPassword.equals(pwd)) {
            String token = UUID.randomUUID().toString();
            TOKEN_STORE.put(token, System.currentTimeMillis() + TOKEN_EXPIRE_MS);
            // 登录时顺带清理过期 Token
            TOKEN_STORE.values().removeIf(v -> v <= System.currentTimeMillis());
            return Result.ok(Map.of("token", token));
        }
        return Result.unauthorized("管理员密码错误");
    }

    /** 用户列表 */
    @GetMapping("/users")
    public Result<?> listUsers(@RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        return Result.ok(customerService.findAll());
    }

    /** 删除用户（级联删除资产和银行卡） */
    @DeleteMapping("/users/{id}")
    public Result<?> deleteUser(@PathVariable Integer id,
                                @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        assetMapper.deleteByCustomerId(id);
        bankCardMapper.deleteByCustomerId(id);
        customerService.deleteById(id);
        return Result.ok("已删除");
    }

    /** 理财产品上下架 */
    @PutMapping("/financial/{id}/status")
    public Result<?> updateFinancialStatus(@PathVariable Integer id,
                                            @RequestBody Map<String, String> body,
                                            @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        financialProductService.updateStatus(id, body.get("status"));
        return Result.ok("状态已更新");
    }

    /** 保险产品上下架 */
    @PutMapping("/insurance/{id}/status")
    public Result<?> updateInsuranceStatus(@PathVariable Integer id,
                                            @RequestBody Map<String, String> body,
                                            @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        insuranceService.updateStatus(id, body.get("status"));
        return Result.ok("状态已更新");
    }

    /** 基金产品上下架 */
    @PutMapping("/fund/{id}/status")
    public Result<?> updateFundStatus(@PathVariable Integer id,
                                       @RequestBody Map<String, String> body,
                                       @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        fundService.updateStatus(id, body.get("status"));
        return Result.ok("状态已更新");
    }

    /** 添加理财产品 */
    @PostMapping("/financial/add")
    public Result<?> addFinancial(@RequestBody FinancialProduct product,
                                   @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        financialProductService.insert(product);
        return Result.ok(Map.of("id", product.getProductId()));
    }

    /** 添加保险产品 */
    @PostMapping("/insurance/add")
    public Result<?> addInsurance(@RequestBody Insurance insurance,
                                   @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        insuranceService.insert(insurance);
        return Result.ok(Map.of("id", insurance.getInsuranceId()));
    }

    /** 添加基金产品 */
    @PostMapping("/fund/add")
    public Result<?> addFund(@RequestBody Fund fund,
                              @RequestHeader(value = "X-Admin-Token", required = false) String token) {
        if (!checkToken(token)) return Result.unauthorized("未授权访问");
        fundService.insert(fund);
        return Result.ok(Map.of("id", fund.getFundId()));
    }
}
