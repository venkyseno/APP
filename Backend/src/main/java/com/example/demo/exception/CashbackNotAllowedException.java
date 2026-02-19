package com.example.demo.exception;

public class CashbackNotAllowedException extends BusinessException {

    public CashbackNotAllowedException(String message) {
        super("CASHBACK_NOT_ALLOWED", message);
    }
}
