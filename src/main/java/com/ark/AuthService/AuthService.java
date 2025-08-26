package com.ark.AuthService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ark.Repo.UserRepo;
import com.ark.dto.LoginRequest;
import com.ark.dto.RegisterRequest;
import com.ark.jwt.JWTUtil;
import com.ark.model.User;

@Service
public class AuthService {
	
	@Autowired
	private UserDetailsService userDetailsService;


    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    

    public String login(LoginRequest request) {
        // 1. Check if email & password are correct
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.email, request.password)
        );

        // 2. Get the user from the database
        User user = userRepo.findByEmail(request.email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // 3. (Optional) Load user for Spring Security
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.email);

        // 4. Generate JWT token
        return jwtUtil.generateToken(user.getId(), user.getEmail(), user.getRole());
    }

    public String register(RegisterRequest request) {
        if (userRepo.findByEmail(request.email).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setRole(request.role); // optional: set role if coming in request
        user.setName(request.name);
        userRepo.save(user);

        return "Registration successful";
    }
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
    
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

}
