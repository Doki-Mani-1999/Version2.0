package com.ark.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Service.NotificationService;
import com.ark.model.Notification;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(origins = "http://localhost:3000")
public class NotificationController {

    @Autowired
    private NotificationService service;
    
    
    @GetMapping
    public ResponseEntity<List<Notification>> AllNotifications() {
        List<Notification> notifications = service.getAllNotifications();
        return ResponseEntity.ok(notifications);
    }

    

    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markRead(@PathVariable Long id) {
        boolean updated = service.markAsRead(id);
        return updated
            ? ResponseEntity.noContent().build()
            : ResponseEntity.notFound().build();
    }
}
