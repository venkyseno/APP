package com.example.demo.exception;

public class InvalidCaseStateException extends BusinessException {

    public InvalidCaseStateException(String message) {
        super("INVALID_CASE_STATE", message);
    }
}
