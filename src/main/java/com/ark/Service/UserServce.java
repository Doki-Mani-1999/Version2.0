package com.ark.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ark.Repo.UserRepo;
import com.ark.model.User;
import com.ark.model.UserInfo;

import jakarta.transaction.Transactional;

@Service



public class UserServce{

	@Autowired
 private UserRepo userRepository;

 
  
 
  
  
    public User getUserByEmail(String email){
     return userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User not found"));
}
}