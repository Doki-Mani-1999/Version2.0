package com.ark.Controller;



import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ark.Service.AdminService;
import com.ark.dto.UserInfoResponse;
import com.ark.dto.UserStausUpdateRequest;
import com.ark.model.User;

@RestController
@RequestMapping("/api/admin")


public class AdminController{

@Autowired
private AdminService adminService;



@PutMapping("/user/status")
public UserInfoResponse updateUserStatus(@RequestBody UserStausUpdateRequest reuquest )
{
return adminService.updateUserStatus(reuquest);
}


@GetMapping("/users")
public List<User>getAllUsers(){
  return adminService.getAllUsers();
}


@GetMapping("/users/{role}")
public List<UserInfoResponse>getUserByRole(@PathVariable String role ){
return adminService.getUsersByRole(role);
}
}
