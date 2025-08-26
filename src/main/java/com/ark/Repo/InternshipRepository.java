package com.ark.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ark.model.Opportunity;

public interface InternshipRepository extends JpaRepository<Opportunity, Long> {
    
    // Search in multiple fields (title, description, location)
    @Query("SELECT o FROM Opportunity o WHERE " +
           "LOWER(o.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(o.description) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(o.location) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Opportunity> searchOpportunities(@Param("query") String query);
    
    // Find by recruiter ID
    List<Opportunity> findByPostedBy_Id(Long recruiterId);
    
    // Find internships by type
    List<Opportunity> findByTypeIgnoreCase(String type);
}