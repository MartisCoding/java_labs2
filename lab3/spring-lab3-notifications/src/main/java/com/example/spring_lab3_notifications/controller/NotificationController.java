package com.example.spring_lab3_notifications.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_lab3_notifications.service.NotificationManager;

@RestController
public class NotificationController {

    private final NotificationManager notificationManager;

    public NotificationController(NotificationManager notificationManager, ApplicationContext applicationContext) {
        this.notificationManager = notificationManager;
    }

    @GetMapping("/notify")
    public String notifyUser(
        @RequestParam String message,
        @RequestParam String recipient,
        @RequestParam String serviceType
    ) {
        notificationManager.notify(serviceType, message, recipient);
        return "Message sent";
    }
}
