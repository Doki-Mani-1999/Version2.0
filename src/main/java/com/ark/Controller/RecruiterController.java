package com.ark.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Service.RecruiterService;
import com.ark.dto.RecuriterDTO;
import com.ark.dto.jobDto;
import com.ark.model.Opportunity;
import com.ark.model.Recruiter;

@RestController
@RequestMapping("/api/recruiters")

public class RecruiterController{

    
  
@Autowired 
private RecruiterService recruiterService;


    


@PostMapping("/register")

public ResponseEntity<Recruiter> register (@RequestBody RecuriterDTO request){
      return ResponseEntity.ok(recruiterService.saveRecruiter(request));
  }


@PostMapping ("/all")

public ResponseEntity<List<RecuriterDTO>>getAll(){
 return ResponseEntity.ok(recruiterService.getAllRecruiters());
}

@GetMapping("{recruiterEmail}")
public ResponseEntity<RecuriterDTO>getByRecriterEmail(@PathVariable String recruiterEmail) throws Exception{
    return ResponseEntity.ok(recruiterService.getByRecruiterEmail(recruiterEmail));
}



@PostMapping("/profile")

public ResponseEntity<Recruiter>saveProfile(@RequestBody RecuriterDTO dto){
    return ResponseEntity.ok(recruiterService.saveRecruiter(dto));
}

@PostMapping("/job")
public ResponseEntity<Opportunity>postJobs(@RequestBody jobDto request) throws Exception{
	
	
 return ResponseEntity.ok(recruiterService.postJob(request));
}

@GetMapping("/jobs/{email}")
public ResponseEntity<List<Opportunity>> getPostedJob(@PathVariable String email) throws Exception{
	
	
return ResponseEntity.ok(recruiterService.getPostedJob(email));
}
@GetMapping("/jobs")
public ResponseEntity<List<Opportunity>> getAllJobs(){
 return ResponseEntity.ok(recruiterService.getAllJobs());
}

}
