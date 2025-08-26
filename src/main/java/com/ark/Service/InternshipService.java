package com.ark.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.InternshipRepository;
import com.ark.model.Opportunity;

@Service
public class InternshipService {
	
    @Autowired
    private InternshipRepository internshipRepository;
    
    // Search opportunities across multiple fields
    public List<Opportunity> searchOpportunities(String query) {
        return internshipRepository.searchOpportunities(query);
    }
    
    // Get opportunities by recruiter
    public List<Opportunity> getByRecruiterId(Long recruiterId) {
        return internshipRepository.findByPostedBy_Id(recruiterId);
    }
    
    // Get opportunities by type (internship/job)
    public List<Opportunity> getByType(String type) {
        return internshipRepository.findByTypeIgnoreCase(type);
    }
    
    // Save opportunity
    public Opportunity saveOpportunity(Opportunity opportunity) {
        return internshipRepository.save(opportunity);
    }
}