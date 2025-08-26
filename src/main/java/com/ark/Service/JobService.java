package com.ark.Service;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.JobRepository;
import com.ark.dto.jobDto;
import com.ark.model.Opportunity;


@Service
public class JobService {
	
	
   @Autowired
   private JobRepository jobRepository;
   
   
   public Iterable<Opportunity> searchByTitle(String title) {
       return jobRepository.findByTitleContainingIgnoreCase(title);
   }
   public Iterable<Opportunity> getJobsByRecruiter(Long recruiterId) {
       return jobRepository.findByPostedBy_Id(recruiterId);
   }
   public Opportunity postJob(Opportunity job) {
       return jobRepository.save(job);
   }
   
   public String jobPost(jobDto request){
	   Opportunity job = new Opportunity();
	   
	   job.setTitle(request.getTitle());
	 job.setDescription(request.getDescription());
	 job.setCompanyName(request.getCompanyName());
	 job.setLocation(request.getLocation());
	 job.setType(request.getType());
	 job.setDurationWeeks(request.getDurationWeeks());
	 job.setSkills(request.getSkills());
	     
	 jobRepository.save(job);

	 return "Job post got saved";
	 }

	 public List<Opportunity> getAllJobs(){
	  return jobRepository.GetAll();
	 }


	 

	 public List<Opportunity> searchByCompanyName(String ComapnyName){
	 return jobRepository.CompanyName(ComapnyName);
	 }

}