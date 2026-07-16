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

import com.financial.entity.BankCard;
import com.financial.mapper.BankCardMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bank_card")
// 控制器类：处理BankCard相关的 HTTP 请求
public class BankCardController {
    private final BankCardMapper bankCardMapper;

    // BankCardController方法

    public BankCardController(BankCardMapper bankCardMapper) {
        this.bankCardMapper = bankCardMapper;
    }

    @GetMapping("/customer/{customerId}")
    // findByCustomerId方法

    public List<BankCard> findByCustomerId(@PathVariable Integer customerId) {
        return bankCardMapper.findByCustomerId(customerId);
    }

    @PostMapping("/add")
    // add方法

    public ResponseEntity<?> add(@RequestBody BankCard bankCard) {
        bankCardMapper.insert(bankCard);
        return ResponseEntity.ok(Map.of("message", "添加成功"));
    }
}
