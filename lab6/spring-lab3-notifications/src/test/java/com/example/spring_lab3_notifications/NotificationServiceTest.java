package com.example.spring_lab3_notifications;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.spring_lab3_notifications.model.dto.NotificationDto;
import com.example.spring_lab3_notifications.model.entity.Notification;
import com.example.spring_lab3_notifications.model.entity.User;
import com.example.spring_lab3_notifications.model.enums.NotificationChannel;
import com.example.spring_lab3_notifications.repository.NotificationRepository;
import com.example.spring_lab3_notifications.repository.UserRepository;
import com.example.spring_lab3_notifications.service.NotificationService;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {
    
    @Mock
    private NotificationRepository notificationRepository;
    
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void shouldCreateNotification() {
        User user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");

        NotificationDto notification = NotificationDto.builder()
            .title("Test Notification")
            .message("Test notification")
            .channel(NotificationChannel.EMAIL)
            .recipientId(1L)
            .build();

        Notification savedNotification = new Notification();
        savedNotification.setTitle(notification.getTitle());
        savedNotification.setMessage(notification.getMessage());
        savedNotification.setChannel(notification.getChannel());
        savedNotification.setRecipient(user);

        when(notificationRepository.save(any(Notification.class))).thenReturn(savedNotification);

        Notification result = notificationService.createNotification(notification);
        assertEquals("Test Notification", result.getTitle());
        assertEquals("Test notification", result.getMessage());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(user, result.getRecipient());
    }

    @Test
    void shouldGetNotificationById() {
        Notification notification = new Notification();
        notification.setId(1L);
        notification.setTitle("Test Notification");
        notification.setMessage("Test notification");
        notification.setChannel(NotificationChannel.EMAIL);
        notification.setRecipient(new User());

        when(notificationRepository.findById(1L)).thenReturn(Optional.of(notification));

        Notification result = notificationService.getNotificationById(1L);
        assertEquals("Test Notification", result.getTitle());
        assertEquals("Test notification", result.getMessage());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(notification.getRecipient(), result.getRecipient());
    }

    @Test
    void shouldThrowExceptionWhenNotificationNotFound() {
        when(notificationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            notificationService.getNotificationById(1L);
        });
    }
}
