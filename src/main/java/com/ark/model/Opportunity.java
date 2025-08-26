package com.ark.model;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name="Job")
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class Opportunity {

    public Opportunity(String string) {
		// TODO Auto-generated constructor stub
	}
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "posted_by_id") // Optional: for clarity in DB schema
    private User postedBy; // Recruiter

    public String title;
    private String description;
    private String type; // JOB or INTERNSHIP
    private String location;
    
    private String companyName;
    private Date startDate;
    private boolean remote;
    private int durationWeeks;
    private double stipend;
    private LocalDate postedAt;
    private String Skills;
    private String email;
   

   
}
