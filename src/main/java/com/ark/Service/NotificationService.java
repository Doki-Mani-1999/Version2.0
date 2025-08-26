package com.ark.Service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.NotificationRepository;
import com.ark.model.Notification;

import jakarta.transaction.Transactional;

// Service
@Service
public class NotificationService {
	
   @Autowired
   private NotificationRepository notificationRepository;
   
   public Optional<Notification> getByUserId(Long userId) {
       return notificationRepository.findById(userId);
   }
   public Notification sendNotification(Notification notification) {
       return notificationRepository.save(notification);
   }
   
   @Transactional
   public boolean markAsRead(Long id) {
       return notificationRepository.markAsRead(id) > 0;
   }

   
   // Alternative: load, modify, and save
   @Transactional
   public boolean markAsReadAlternative(Long id) {
       return notificationRepository.findById(id)
           .map(n -> {
               n.setRead(true);
               notificationRepository.save(n);
               return true;
           })
           .orElse(false);
   }
   
  
public List<Notification> getAllNotifications() {
	// TODO Auto-generated method stub
	 return notificationRepository.findAll(); 
}

}
