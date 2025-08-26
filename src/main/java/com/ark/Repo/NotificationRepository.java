package com.ark.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ark.model.Notification;

import jakarta.transaction.Transactional;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
	
	
	@Modifying
    @Transactional
    @Query("UPDATE Notification n SET n.isRead = true WHERE n.id = :id")
    int markAsRead(@Param("id") Long id);

    
    // ✅ Get all notifications for a user by recipient ID
    List<Notification> findByRecipient_Id(Long userId);

    // ✅ Optional: Get only unread notifications
    List<Notification> findByRecipient_IdAndIsReadFalse(Long userId);

    // ✅ Optional: Get notifications sorted by latest first
    List<Notification> findByRecipient_IdOrderByTimestampDesc(Long userId);
    
}