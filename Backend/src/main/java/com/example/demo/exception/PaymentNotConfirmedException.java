package com.example.demo.exception;

public class PaymentNotConfirmedException extends BusinessException {

    public PaymentNotConfirmedException() {
        super("PAYMENT_NOT_CONFIRMED",
              "Payment not confirmed. Case cannot be closed.");
    }
}
