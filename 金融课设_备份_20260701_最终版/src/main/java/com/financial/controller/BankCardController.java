package com.financial.controller;

import com.financial.entity.BankCard;
import com.financial.mapper.BankCardMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bank_card")
public class BankCardController {
    private final BankCardMapper bankCardMapper;

    public BankCardController(BankCardMapper bankCardMapper) {
        this.bankCardMapper = bankCardMapper;
    }

    @GetMapping("/customer/{customerId}")
    public List<BankCard> findByCustomerId(@PathVariable Integer customerId) {
        return bankCardMapper.findByCustomerId(customerId);
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody BankCard bankCard) {
        bankCardMapper.insert(bankCard);
        return ResponseEntity.ok(Map.of("message", "添加成功"));
    }
}
