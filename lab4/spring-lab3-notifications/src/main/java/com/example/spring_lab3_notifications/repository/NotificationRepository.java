package com.example.spring_lab3_notifications.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.spring_lab3_notifications.model.entity.Notification;
import com.example.spring_lab3_notifications.model.enums.NotificationChannel;
import com.example.spring_lab3_notifications.model.enums.NotificationStatus;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatus(NotificationStatus status);
    List<Notification> findByChannel(NotificationChannel channel);
    List<Notification> findByRecipientId(Long userId);
    List<Notification> findByStatusAndChannel(NotificationStatus status, NotificationChannel channel);
    List<Notification> findByStatusOrderByCreatedAtAsc(NotificationStatus status);
    @Query("""
            SELECT n FROM Notification n WHERE n.status = :status AND n.channel = :channel
            """)
    List<Notification> findByStatusAndChannelCustom(@Param("status") NotificationStatus status, @Param("channel") NotificationChannel channel);
    @Query(value = """
            SELECT * FROM notifications n WHERE n.status = :status AND n.channel = :channel
            """, nativeQuery = true)
    List<Notification> findNativeByStatusAndChannel(@Param("status") String status, @Param("channel") String channel);
}

