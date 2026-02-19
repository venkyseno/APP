package com.example.demo.controller;

import com.example.demo.model.WithdrawalRequest;
import com.example.demo.service.WithdrawalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
public class WithdrawController {

    private final WithdrawalService withdrawalService;

    @PostMapping("/{userId}/withdraw")
    public WithdrawalRequest withdraw(
            @PathVariable Long userId,
            @RequestBody Map<String, BigDecimal> body
    ) {
        BigDecimal amount = body.get("amount");

        if (amount == null) {
            throw new IllegalArgumentException("Amount is required");
        }

        return withdrawalService.requestWithdrawal(userId, amount);
    }
}
