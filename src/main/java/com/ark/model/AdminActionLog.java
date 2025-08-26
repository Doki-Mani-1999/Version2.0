package com.ark.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data; 
@Entity
@Data
@Table(name="aaction")
public class AdminActionLog {
   @Id @GeneratedValue
   private Long id;
   @ManyToOne
   private User admin;
   private String actionType; // e.g., BLOCK_USER, DELETE_JOB
   private String target;
   private String description;
   private LocalDateTime timestamp;
   
   
       private String username; // denormalized copy
       
       @PrePersist
       private void setUsername() {
           if (admin != null) {
               this.username = admin.getName();
           }
       }
   }
