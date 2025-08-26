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

import com.ark.Service.JobService;
import com.ark.dto.jobDto;
import com.ark.model.Opportunity;

@RestController
@RequestMapping("/jobs")

public class JobController{

@Autowired
private JobService jobService;


@PostMapping("/jobPost")
public ResponseEntity<String>postJob(@RequestBody jobDto request){
 return ResponseEntity.ok(jobService.jobPost(request));
}

@GetMapping("/all")
public ResponseEntity<List<Opportunity>>getAllJobs(){
return ResponseEntity.ok(jobService.getAllJobs());

}

@GetMapping("search/title/{title}")
public ResponseEntity<Iterable<Opportunity>> searchByTitle(@PathVariable String title){
return ResponseEntity.ok(jobService.searchByTitle(title));

}

@GetMapping("/search/companyName/{companyName}")
public ResponseEntity<List<Opportunity>> searchByCompanyName(@PathVariable String companyName){
return ResponseEntity.ok(jobService.searchByCompanyName(companyName));
}


}