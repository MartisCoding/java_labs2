package com.example.spring_lab3_notifications.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_lab3_notifications.model.dto.NotificationDto;
import com.example.spring_lab3_notifications.model.entity.Notification;
import com.example.spring_lab3_notifications.model.enums.NotificationChannel;
import com.example.spring_lab3_notifications.model.enums.NotificationStatus;
import com.example.spring_lab3_notifications.service.NotificationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @RequestMapping("/add")
    public NotificationDto createNotification(@RequestBody @Valid NotificationDto request) {
        Notification response = notificationService.createNotification(request);
        return NotificationDto.builder()
                .title(response.getTitle())
                .message(response.getMessage())
                .channel(response.getChannel())
                .status(response.getStatus())
                .createdAt(response.getCreatedAt())
                .sentAt(response.getSentAt())
                .recipientId(response.getRecipient().getId())
                .build();
    }

    @RequestMapping("/all")
    public List<NotificationDto> getAllNotifications() {
        return notificationService.getAllNotifications().stream()
                .map(notification -> NotificationDto.builder()
                        .title(notification.getTitle())
                        .message(notification.getMessage())
                        .channel(notification.getChannel())
                        .status(notification.getStatus())
                        .createdAt(notification.getCreatedAt())
                        .sentAt(notification.getSentAt())
                        .recipientId(notification.getRecipient().getId())
                        .build())
                .toList();
    }

    @GetMapping("/{id}")
    public NotificationDto getNotificationById(@PathVariable Long id) {
        Notification response = notificationService.getNotificationById(id);
        return NotificationDto.builder()
                .title(response.getTitle())
                .message(response.getMessage())
                .channel(response.getChannel())
                .status(response.getStatus())
                .createdAt(response.getCreatedAt())
                .sentAt(response.getSentAt())
                .recipientId(response.getRecipient().getId())
                .build();
    }

    @PutMapping("/{id}")
    public NotificationDto updateNotification(@PathVariable Long id, @RequestBody @Valid NotificationDto request) {
        Notification response = notificationService.updateNotification(id, request);
        return NotificationDto.builder()
                .title(response.getTitle())
                .message(response.getMessage())
                .channel(response.getChannel())
                .status(response.getStatus())
                .createdAt(response.getCreatedAt())
                .sentAt(response.getSentAt())
                .recipientId(response.getRecipient().getId())
                .build();
    }

    @DeleteMapping("/{id}")
    public void deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
    }

    @GetMapping("/status/{status}")
    public List<NotificationDto> getByStatus(@PathVariable NotificationStatus status) {
        return notificationService.getNotificationsByStatus(status).stream()
                .map(notification -> NotificationDto.builder()
                        .title(notification.getTitle())
                        .message(notification.getMessage())
                        .channel(notification.getChannel())
                        .status(notification.getStatus())
                        .createdAt(notification.getCreatedAt())
                        .sentAt(notification.getSentAt())
                        .recipientId(notification.getRecipient().getId())
                        .build())
                .toList();
    }

    @GetMapping("/channel/{channel}")
    public List<NotificationDto> getByChannel(@PathVariable NotificationChannel channel) {
        return notificationService.getNotificationsByChannel(channel).stream()
                .map(notification -> NotificationDto.builder()
                        .title(notification.getTitle())
                        .message(notification.getMessage())
                        .channel(notification.getChannel())
                        .status(notification.getStatus())
                        .createdAt(notification.getCreatedAt())
                        .sentAt(notification.getSentAt())
                        .recipientId(notification.getRecipient().getId())
                        .build())
                .toList();
    }

    @GetMapping("/recipient/{recipientId}")
    public List<NotificationDto> getByRecipient(@PathVariable Long recipientId) {
        return notificationService.getNotificationsByRecipientId(recipientId).stream()
                .map(notification -> NotificationDto.builder()
                        .title(notification.getTitle())
                        .message(notification.getMessage())
                        .channel(notification.getChannel())
                        .status(notification.getStatus())
                        .createdAt(notification.getCreatedAt())
                        .sentAt(notification.getSentAt())
                        .recipientId(notification.getRecipient().getId())
                        .build())
                .toList();
    }
}
