package com.ark.Service;



import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ark.Repo.JobRepository;
import com.ark.Repo.RecrutiterRepo;
import com.ark.Repo.UserRepo;
import com.ark.dto.RecuriterDTO;
import com.ark.dto.jobDto;
import com.ark.model.Opportunity;
import com.ark.model.Recruiter;
import com.ark.model.User;

@Service
public class RecruiterService {

    
	@Autowired
	private UserRepo userRepository;

 

    
	@Autowired 
	private RecrutiterRepo recruiterRepository;

	@Autowired
	private JobRepository jobrepo;


    

    
	
	public Optional <Recruiter> getByCompanyName(String name) {
		 return recruiterRepository.findByCompanyName(name);
		 }
		

	public Recruiter saveRecruiter(RecuriterDTO request){
		Recruiter recruiter = new Recruiter();
		
		User user = userRepository.findByEmail(request.recruiterEmail).get();

		recruiter.setUser(user);
		recruiter.setCompanyName(request.companyName);
	       recruiter.setRecruiterName(request.recruiterName);
	       recruiter.setCompanyWebsite(request.companyWebsite);
	      
	       recruiter.setRecruiterEmail(request.recruiterEmail);
	       recruiter.setDesignation(request.designation);

	       Recruiter saved=recruiterRepository.save(recruiter);

	     
	     return saved;
	       


	}
	
	
	
	public List<RecuriterDTO> getAllRecruiters() {
	    return recruiterRepository.findAll().stream()
	        .map(r -> {
	            RecuriterDTO dto = new RecuriterDTO();
	            dto.recruiterName =r.getRecruiterName();
	            dto.recruiterEmail=r.getRecruiterEmail();
	            dto.companyName=r.getCompanyName();
	            dto.designation=r.getDesignation();
	            return dto;
	        })
	        .collect(Collectors.toList());
	}


		public RecuriterDTO getByRecruiterEmail (String recruiterEmail) throws Exception{
			Recruiter r =recruiterRepository.findByRecruiterEmail(recruiterEmail);
			
			
		   if(r == null) 
		   {
				throw new Exception("Recruiter not found");
		    }
	
		   
		   RecuriterDTO dto = new RecuriterDTO();
           dto.recruiterName =r.getRecruiterName();
           dto.recruiterEmail=r.getRecruiterEmail();
           dto.companyName=r.getCompanyName();
           dto.designation=r.getDesignation();
           return dto;
		
		   
		    
		   
		   
		}
		
		public Opportunity postJob(jobDto request) throws Exception{
			
			
			System.out.println(request.getPostedById());
			User r =userRepository.findById((long)request.getPostedById()).get();
			System.out.println(r);
			System.out.println(request.recEmail);
			
			
			if(r==null)
			{
				System.out.println("This recuriter not regietr may it is the fake job");
			}
			
			
			Opportunity job = new Opportunity();

			  
			  job.setTitle(request.title);
			  job.setDescription(request.description);
			  job.setType(request.type);
			  job.setStartDate(request.startDate);
			  job.setLocation(request.location);
			  job.setEmail(request.recEmail);
			  job.setCompanyName(request.getCompanyName());
			  job.setDurationWeeks(request.getDurationWeeks());
			  job.setPostedAt(request.getPostedAt());
			  job.setPostedBy(r);
			  job.setRemote(request.isRemote());
			  job.setStipend(request.getStipend());
			  job.setSkills(request.getSkills());
			  
			  	
			  Opportunity save = jobrepo.save(job);
			  System.out.println(save);
			  return save;
			
			
			} 

			public List<Opportunity>getPostedJob(String recruiterEmail){
				
				Recruiter dto = recruiterRepository.findByRecruiterEmail(recruiterEmail);
				
				System.out.println(dto);
				
				List<Opportunity> email = jobrepo.PostedByEmail(recruiterEmail);
				
				System.out.println(email);
			 return email;
			}

			public List<Opportunity> getAllJobs(){
			return jobrepo.findAll();
			}
		
		
}


