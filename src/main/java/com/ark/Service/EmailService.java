package com.ark.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.ark.dto.EmailDto;

@Service
public class EmailService {
	

	@Autowired
	private JavaMailSender mailSender;

	public String sendEmail(EmailDto request) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom("r7207829525@gmail.com");             // Sender
		message.setTo("d2000oki@gmail.com");            // Receiver
		message.setSubject(request.getSubject());
		message.setText(request.getMessage());

		mailSender.send(message);


	    mailSender.send(message);
	    return "Email sent successfully";
	}



}
