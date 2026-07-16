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

import com.financial.entity.Customer;
import com.financial.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
// 控制器类：处理Customer相关的 HTTP 请求
public class CustomerController {
    private final CustomerService customerService;

    // CustomerController方法

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    // 用户注册

    public ResponseEntity<?> register(@RequestBody Customer customer) {
        customerService.register(customer);
        return ResponseEntity.ok(Map.of("message", "注册成功", "customerId", customer.getCustomerId()));
    }

    @PostMapping("/login")
    // 用户登录验证

    public ResponseEntity<?> login(@RequestBody Map<String, String> params) {
        Customer customer = customerService.login(params.get("phone"), params.get("password"));
        if (customer != null) {
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.status(401).body(Map.of("message", "手机号或密码错误"));
    }

    @GetMapping("/{id}")
    // 根据 ID 查询

    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Customer customer = customerService.findById(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/list")
    // 查询所有记录

    public List<Customer> findAll() {
        return customerService.findAll();
    }

    @PutMapping("/{id}")
    // 更新记录

    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody Customer customer) {
        customer.setCustomerId(id);
        customerService.update(customer);
        return ResponseEntity.ok(Map.of("message", "更新成功"));
    }

    @DeleteMapping("/{id}")
    // delete方法

    public ResponseEntity<?> delete(@PathVariable Integer id) {
        customerService.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "删除成功"));
    }
}
