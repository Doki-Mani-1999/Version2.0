package com.ark.model;

import java.time.LocalDateTime;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne; 

@Entity
public class ChatMessage {
   @Id @GeneratedValue
   private Long id;
   @ManyToOne
   private User sender;
   @ManyToOne
   private User recipient;
   private String content;
   private LocalDateTime sentAt;
   private boolean isRead;
}
