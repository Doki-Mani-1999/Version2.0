package com.ark.Service;


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import io.jsonwebtoken.io.IOException;
import jakarta.mail.Multipart;


@Service
public class FileuploadServise {

	
	    @Value("${file.upload-dir}")
	    private String uploadDir;

	    public String upload(MultipartFile file) throws IOException, java.io.IOException {
	        Path dir = Paths.get(uploadDir);
	        if (!Files.exists(dir)) {
	            Files.createDirectories(dir);
	        }

	        String fileName = UUID.randomUUID() + "_" + ((MultipartFile) file).getOriginalFilename();
	        Path target = dir.resolve(fileName);
	        Files.copy(((MultipartFile) file).getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

	        return "/files/" + fileName;
	 
	}

	    
	}
	
