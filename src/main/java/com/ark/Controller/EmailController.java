package com.ark.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Service.EmailService;
import com.ark.dto.EmailDto;

@RestController
@RequestMapping("/api/notifications")
public class EmailController {

	@Autowired
	private EmailService emailService;

	@PostMapping("/send")
	public ResponseEntity<String>send(@RequestBody EmailDto request){
	return ResponseEntity.ok(emailService.sendEmail(request));
	}
	}
