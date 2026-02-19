package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class WhatsAppService {

    public void sendMessage(String toPhone, String message) {

        // PHASE 1: LOG ONLY (NO COST, NO DEPENDENCY)
        System.out.println("📲 WhatsApp message to " + toPhone);
        System.out.println(message);

        // PHASE 2 (later):
        // - Twilio WhatsApp API
        // - Meta WhatsApp Cloud API
    }
}
