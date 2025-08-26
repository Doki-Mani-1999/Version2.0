package com.ark.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne; 


@Entity
public class UploadHistory {
   @Id @GeneratedValue
   private Long id;
   @ManyToOne
   private User user;
   private String fileName;
   private LocalDateTime uploadedAt;
   private String chartTypeGenerated; // 2D/3D
}