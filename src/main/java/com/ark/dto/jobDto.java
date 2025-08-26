package com.ark.dto;

import java.time.LocalDate;
import java.util.Date;

import lombok.Data;


@Data
public class jobDto  {
	
	 public String title;
     public String description;
     public  String type; // JOB or INTERNSHIP
     public String location;
      public Date startDate;
     private boolean remote;
     private int durationWeeks;
     private double stipend;
     public String recEmail;
     private  int  postedById; 
     private String skills;
     private String CompanyName;
     private LocalDate PostedAt;
     
     
     
     

}
