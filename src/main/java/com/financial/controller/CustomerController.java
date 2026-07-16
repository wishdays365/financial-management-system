package com.financial.controller;

import com.financial.entity.Customer;
import com.financial.service.CustomerService;
import com.financial.common.Result;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public Result<?> register(@RequestBody Customer customer) {
        customerService.register(customer);
        return Result.ok(Map.of("message", "注册成功", "customerId", customer.getCustomerId()));
    }

    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> params) {
        Customer customer = customerService.login(params.get("phone"), params.get("password"));
        if (customer != null) {
            return Result.ok(customer);
        }
        return Result.unauthorized("手机号或密码错误");
    }

    @GetMapping("/{id}")
    public Result<?> findById(@PathVariable Integer id) {
        Customer customer = customerService.findById(id);
        if (customer != null) {
            return Result.ok(customer);
        }
        return Result.notFound("用户不存在");
    }

    @GetMapping("/list")
    public Result<List<Customer>> findAll() {
        return Result.ok(customerService.findAll());
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Integer id, @RequestBody Customer customer) {
        customer.setCustomerId(id);
        customerService.update(customer);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        customerService.deleteById(id);
        return Result.ok("删除成功");
    }
}
