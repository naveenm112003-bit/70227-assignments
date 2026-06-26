package com.wip.springjwtdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wip.springjwtdemo.dto.AuthRequest;
import com.wip.springjwtdemo.dto.AuthResponse;
import com.wip.springjwtdemo.entity.User;
import com.wip.springjwtdemo.repository.UserRepository;
import com.wip.springjwtdemo.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		
		userRepository.save(user);
		return "User Registered Successfully... ";
	}
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request) {
		
		
		String token = jwtUtil.generateToken(request.getUsername());
		return new AuthResponse(token);
	}
	
	
}
