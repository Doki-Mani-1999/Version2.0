package com.ark.model;



import java.time.LocalDate;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="App")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {
    
	@Id 
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private Long jobId;
    
    @ManyToOne
    private  User student;
    
    @ManyToOne
    private Opportunity opportunity;
    
    private String status; // APPLIED, SHORTLISTED, REJECTED
    private LocalDate appliedAt;
    
    // Getters and Setters
}
