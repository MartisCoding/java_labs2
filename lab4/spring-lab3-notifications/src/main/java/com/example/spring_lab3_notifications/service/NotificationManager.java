package com.example.spring_lab3_notifications.service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationManager {
    
    private final Map<String, MessageService> services;

    @Autowired
    public NotificationManager(List<MessageService> services) {
        this.services = services.stream()
                .collect(Collectors.toMap(MessageService::getServiceType, Function.identity()));
    }

    public void notify(String serviceType, String message, String recipient) {
        MessageService service = services.get(serviceType);
        if (service != null) {
            service.sendMessage(message, recipient);
        } else {
            throw new IllegalArgumentException("Unknown service type: " + serviceType);
        }
    }
}
