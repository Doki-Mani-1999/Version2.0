package com.ark.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Service.studentService;
import com.ark.dto.StudentDto;

@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController{

@Autowired
private studentService studentService;

@PostMapping("/profile")
public ResponseEntity<String> save(@RequestBody StudentDto dto){
return ResponseEntity.ok(studentService.createOrUpdate(dto));
}


@GetMapping("profile/{email}")
public ResponseEntity<String>get(@PathVariable("email") String email){
return ResponseEntity.ok("Data by email  " + studentService.getProfile(email));
}


}
