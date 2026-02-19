package com.example.demo.controller;

import com.example.demo.model.UserWallet;
import com.example.demo.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/wallets")
@RequiredArgsConstructor
public class AdminWalletController {

    private final WalletService walletService;

    @GetMapping("/{userId}")
    public UserWallet getWallet(@PathVariable Long userId) {
        return walletService.getWallet(userId);
    }
}
