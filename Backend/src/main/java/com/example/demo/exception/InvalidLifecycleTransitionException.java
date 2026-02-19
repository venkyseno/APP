package com.example.demo.exception;

public class InvalidLifecycleTransitionException extends BusinessException {

    public InvalidLifecycleTransitionException(String message) {
        super("INVALID_LIFECYCLE_TRANSITION", message);
    }
}
