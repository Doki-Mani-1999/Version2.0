package com.ark.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ark.Repo.AdminRepository;
import com.ark.Repo.UserInfoRepository;
import com.ark.Repo.UserRepo;
import com.ark.dto.UserInfoResponse;
import com.ark.dto.UserStausUpdateRequest;
import com.ark.model.AdminActionLog;
import com.ark.model.User;
import com.ark.model.UserInfo;

@Service
public class AdminService {
	
	 
	   @Autowired
	   private UserInfoRepository userInfoRepository;
	   
	   @Autowired
	   private UserRepo userRepository;
	   
   @Autowired
   private AdminRepository adminRepository;
   
   public Optional<AdminActionLog> getByUsername(String username) {
       return adminRepository.findByUsername(username);
   }
   public AdminActionLog saveAdmin(AdminActionLog admin) {
       return adminRepository.save(admin);
   }
  

   public UserInfoResponse updateUserStatus(UserStausUpdateRequest request){

	   User user = userRepository.findByEmail(request.email)
			    .orElseThrow(() -> new UsernameNotFoundException("User not found: " + request.email));
            user.setActive(false);
            UserInfo a = new UserInfo();
           
            a.setIsactive(user.isActive());
            a.setRole(user.getRole());
            a.setEmail(user.getEmail());
           
            
                      
         return  toResponse(a);
   }

      public List<User>getAllUsers(){
    	  List<User> all = userRepository.findAll();
    	 
    	  
       return all;
   }


   public List<UserInfoResponse>getUsersByRole(String role){
     return userInfoRepository.findByRole(role.toUpperCase()).stream().map(this::toResponse).collect(Collectors.toList());
   }

   public  UserInfoResponse toResponse(UserInfo user){
	   
    return new UserInfoResponse (user.getEmail(), user.getRole(),user.isIsactive(),user.getId());
   }

}
