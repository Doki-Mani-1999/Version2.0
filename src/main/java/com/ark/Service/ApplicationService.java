

package com.ark.Service;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.ApplicationRepository;
import com.ark.Repo.JobRepository;
import com.ark.Repo.StudentRepository;
import com.ark.Repo.UserRepo;
import com.ark.dto.ApplicationRequest;
import com.ark.dto.ApplicationResponse;
import com.ark.model.Application;
import com.ark.model.Opportunity;
import com.ark.model.User;



@Service

public class ApplicationService {
	
	@Autowired
	   private JobRepository jobRepository;
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
 private UserRepo userRepository;
	
	
    private static final String ArrayList = null;
	@Autowired
    private ApplicationRepository applicationRepository;
	private String arraylist2;
    
    public List<Application> getByStudentId(Long studentId) {
        return applicationRepository.findByStudent_Id(studentId);
    }
    
    public List<Application> getByOpportunityId(Long opportunityId) {
        return applicationRepository.findByOpportunity_Id(opportunityId);
    }
    
//    // Alternative method using jobId alias
//    public Optional<Application> getByJobId(Long jobId) {
//        return applicationRepository.findById(jobId);
//    }
    
    public Application apply(Application application) {
       
    	return applicationRepository.save(application);
    }
    
    
    
    
    //////////////////////////////////////////


	
	public ApplicationResponse apply(ApplicationRequest request) {
	    
	    // 1. Check if already applied
	    Optional<Application> existing = applicationRepository
	        .findByStudentEmailAndOpportunity_Id(request.studentEmail, request.JobId);
	    
	    if (existing.isPresent()) {
	        throw new RuntimeException("Already applied");
	    }
	    // 3. Fetch job Opportunity
	    Opportunity job = jobRepository.findById(request.JobId)
		        .orElseThrow(() -> new RuntimeException("Job not found"));
	     
		    System.out.println(job);

	    // 2. Fetch student User
	    User studentUser = userRepository.findByEmail(request.studentEmail)
	        .orElseThrow(() -> new RuntimeException("Student user not found"));

	    System.out.println(studentUser);
	
	   
	    // 4. Create Application
	    Application app = Application.builder()
	        .student(studentUser)
	        .opportunity(job)
	        .status("applied")
	        .appliedAt(LocalDate.now()) // if you have field
	        .build();

	    // 5. Save Application
	    Application saved = applicationRepository.save(app);

	    // 6. Prepare response
	    ApplicationResponse response = new ApplicationResponse();

	    response.studentEmail = saved.getStudent().getEmail();
	    response.status = saved.getStatus();
	    response.id = saved.getJobId(); // <-- this is the Application's primary key
	    response.JobId = saved.getOpportunity().getId(); // <-- this is the actual Job's id

	    
	    return response;
	}

 










public List<ApplicationResponse>getApplicationsByStudent(String studentEmail){
  List<Application> finfBStudentEmail = applicationRepository.findByStudent_Email(studentEmail);
  java.util.ArrayList<ApplicationResponse> ar = new ArrayList<ApplicationResponse>();
      for(Application e: finfBStudentEmail)
      {
    	  ApplicationResponse ars = new ApplicationResponse();
    	  ars.id = e.getJobId();
    	  ars.JobId=e.getStudent().getId();
    	  ars.studentEmail=e.getStudent().getEmail();
    	  ars.status=e.getStatus();
    	  
    	  ar.add(ars);
    	  
    	  
      }
      return ar;
		   
}


public List<ApplicationResponse>getApplicationByJob(Long jobId){
	
  List<Application> jobId2 = applicationRepository.findByJobId(jobId);
  

  java.util.ArrayList<ApplicationResponse> ar = new ArrayList<ApplicationResponse>();
  for(Application e: jobId2)
  {
	  ApplicationResponse ars = new ApplicationResponse();
	  ars.JobId= e.getJobId();
	  ars.id = e.getOpportunity().getId();
	  
	  
	  ars.studentEmail=e.getStudent().getEmail();
	  ars.status=e.getStatus();
	  
	  ar.add(ars);
	  
	  
  }
  return ar;
		 //map(this::mapResponse).collect(Collector.toList());
}


private ApplicationResponse mapReponse(Application app){
    return new ApplicationResponse(app.getJobId(),app.getStudent().getEmail(),app.getJobId(),app.getStatus());
}

   
}


