package com.ark.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@Table(name="stud")
public class StudentProfile {
   public StudentProfile(String string) {
		// TODO Auto-generated constructor stub
	}
    @Id
   private Long userId; // also foreign key


   @OneToOne
   @MapsId
   @JoinColumn(name = "user_id")
   public User user;
   private String university;
   private String degree;
   private Integer yearOfStudy;
   private String resumeUrl;
   private String Course; 
   private String email;
   private String name;
  

}

