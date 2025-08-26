package com.ark.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ark.model.Recruiter;

@Repository
public interface RecrutiterRepo extends JpaRepository<Recruiter,Long>{
	
    Recruiter findByRecruiterEmail(String recruiterEmail);
    
    Optional<Recruiter> findByCompanyName(String companyName);
}


