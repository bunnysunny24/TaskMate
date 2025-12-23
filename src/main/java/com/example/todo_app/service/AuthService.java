package com.example.todo_app.service;

import com.example.todo_app.dto.RegisterDto;
import com.example.todo_app.dto.JwtAuthResponse;
import com.example.todo_app.dto.LoginDto;

//import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthService{
	String register(RegisterDto registerDto);
	
	JwtAuthResponse Login(LoginDto loginDto);

}
