package com.ark.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data; 

@Entity
@Data
public class Notification {
   @Id @GeneratedValue
   private Long id;
   @ManyToOne
   private User recipient;
   private String message;
   private boolean isRead;

   private LocalDateTime timestamp;

   public Long getId() {
	return id;
   }

   public User getRecipient() {
	return recipient;
   }

   public String getMessage() {
	return message;
   }

   public boolean isRead() {
	return isRead;
   }

   public LocalDateTime getTimestamp() {
	return timestamp;
   }
   
   
}