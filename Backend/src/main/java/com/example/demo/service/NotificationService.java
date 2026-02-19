package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    // For now: console log (later WhatsApp API)
    public void notifyWorker(String phone, String message) {
        System.out.println("📲 WhatsApp to WORKER (" + phone + "): " + message);
    }

    public void notifyUser(Long userId, String message) {
        System.out.println("📲 WhatsApp to USER (" + userId + "): " + message);
    }

    public void notifyAdmin(String message) {
        System.out.println("📲 WhatsApp to ADMIN: " + message);
    }
}
