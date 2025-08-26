 package com.ark.Repo;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ark.model.Opportunity;


public interface JobRepository extends JpaRepository<Opportunity, Long> {
	
	
	 Iterable<Opportunity> findByTitleContainingIgnoreCase(String title);
	 Iterable<Opportunity> findByPostedBy_Id(Long recruiterId);
	 
	// String SaveTheData(Opportunity e);
	 
	 @Query("SELECT o FROM Opportunity o")
	 List<Opportunity>  GetAll();
	 
	 List<Opportunity> CompanyName(String Companyname);
	 

	 @Query("SELECT o FROM Opportunity o WHERE LOWER(o.email) = LOWER(:email)")
	 List<Opportunity> PostedByEmail(@Param("email") String email);

 
	 
	}
