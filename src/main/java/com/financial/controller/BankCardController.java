package com.financial.controller;

import com.financial.entity.BankCard;
import com.financial.mapper.BankCardMapper;
import com.financial.common.Result;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bank_card")
public class BankCardController {
    private final BankCardMapper bankCardMapper;

    public BankCardController(BankCardMapper bankCardMapper) {
        this.bankCardMapper = bankCardMapper;
    }

    @GetMapping("/customer/{customerId}")
    public Result<List<BankCard>> findByCustomerId(@PathVariable Integer customerId) {
        return Result.ok(bankCardMapper.findByCustomerId(customerId));
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody BankCard bankCard) {
        bankCardMapper.insert(bankCard);
        return Result.ok("添加成功");
    }
}
