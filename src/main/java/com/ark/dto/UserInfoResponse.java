package com.ark.dto;


public class UserInfoResponse {
	
	
	

	
	
	
	
	public String email;
    public String role;
    public boolean isActive;
    public Long PostId;
	public UserInfoResponse(String email, String role, boolean isActive,Long PostId) {
		super();
		this.email = email;
		this.role = role;
		this.isActive = isActive;
		this.PostId=PostId;
		
	} 
    
    

}
