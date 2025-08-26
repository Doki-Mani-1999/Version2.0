package com.ark.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ark.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    
    // Find applications by student ID (using relationship path)
    List<Application> findByStudent_Id(Long studentId);
    
    // Find applications by opportunity ID (using relationship path)
    List<Application> findByOpportunity_Id(Long opportunityId);
    
//    // Alternative with @Query (if you prefer)
//    @Query("SELECT a FROM Application a WHERE a.opportunity.id = :jobId")
//   List<Application> findByJobId(@Param("jobId") Long jobId);
    
    
    @Query("SELECT a FROM Application a WHERE LOWER(a.student.email) = LOWER(:email) AND a.opportunity.id = :jobId")
    Optional<Application> findByStudentEmailAndOpportunity_Id(@Param("email") String email, @Param("jobId") Long jobId);


    
    List<Application>findByStudent_Email(String studentEmail);
    
    List<Application>findByJobId(Long jobId);
     

}