package com.example.demo.exception;

public class BusinessException extends RuntimeException {

    private final String errorCode;

    // ✅ Simple constructor (most used)
    public BusinessException(String message) {
        super(message);
        this.errorCode = "BUSINESS_ERROR";
    }

    // ✅ Advanced constructor (future use)
    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
