package com.financial.controller;

import com.financial.entity.Customer;
import com.financial.service.CustomerService;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<?> register(@RequestBody Customer customer) {
        customerService.register(customer);
        return ResponseEntity.ok(Map.of("message", "注册成功", "customerId", customer.getCustomerId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> params) {
        Customer customer = customerService.login(params.get("phone"), params.get("password"));
        if (customer != null) {
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.status(401).body(Map.of("message", "手机号或密码错误"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id) {
        Customer customer = customerService.findById(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/list")
    public List<Customer> findAll() {
        return customerService.findAll();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody Customer customer) {
        customer.setCustomerId(id);
        customerService.update(customer);
        return ResponseEntity.ok(Map.of("message", "更新成功"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        customerService.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "删除成功"));
    }
}
