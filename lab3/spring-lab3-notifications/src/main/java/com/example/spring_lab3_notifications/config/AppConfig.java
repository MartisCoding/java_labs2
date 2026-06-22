package com.example.spring_lab3_notifications.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.example.spring_lab3_notifications.service.EmailService;
import com.example.spring_lab3_notifications.service.PushService;
import com.example.spring_lab3_notifications.service.SmsService;
import com.example.spring_lab3_notifications.service.NotificationManager;

@ComponentScan("com.example.spring_lab3_notifications")
public class AppConfig {
}
