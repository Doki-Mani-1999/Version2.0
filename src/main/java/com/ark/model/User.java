package com.ark.model;


 
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

// For date only
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="Mani")
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class User {
 public User(String string, Long long1) {
		// TODO Auto-generated constructor stub
	}
 



@Id @GeneratedValue
 private Long id;
 private String name;
 
 @NonNull
 private String email;
 private String password;

 private String role; // STUDENT, RECRUITER, ADMIN
 private boolean isActive;
 @CreationTimestamp
 private LocalDate createdAt  ;
 
 @UpdateTimestamp	
 private LocalDate lastLogin;

public User orElseThrow(Object object) {
	// TODO Auto-generated method stub
	return null;
}

 
 
 
 
 
}
