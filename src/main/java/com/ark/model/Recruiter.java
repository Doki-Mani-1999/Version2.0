package com.ark.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Ree")
public class Recruiter {
   @Id
   private Long userId;
   @OneToOne
   @MapsId
   private User user;
   private String companyName;
   private String designation;
   private String companyWebsite;
   public String recruiterEmail;
   private String recruiterName;
}