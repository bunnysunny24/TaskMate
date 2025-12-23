// This package defines where the class is located in your project structure
package com.example.todo_app.controller;

// Importing necessary Spring and custom classes
import org.springframework.beans.factory.annotation.Autowired;         // Used for dependency injection
import org.springframework.http.HttpStatus;                         // Represents standard HTTP status codes
import org.springframework.http.ResponseEntity;                     // Represents an entire HTTP response (status + body)
import org.springframework.web.bind.annotation.PostMapping;          // Maps HTTP POST requests to handler methods
import org.springframework.web.bind.annotation.RequestBody;          // Maps the HTTP request body to a method parameter
import org.springframework.web.bind.annotation.RequestMapping;       // Defines base URL for all endpoints in this controller
import org.springframework.web.bind.annotation.RestController;       // Marks this class as a RESTful controller

// Importing your custom DTOs and service
import com.example.todo_app.dto.JwtAuthResponse;                     // DTO for sending JWT token back to client
import com.example.todo_app.dto.LoginDto;                            // DTO for login request (username/email + password)
import com.example.todo_app.dto.RegisterDto;                         // DTO for registration request (username, email, password, etc.)
import com.example.todo_app.service.AuthService;                     // Business logic for authentication and registration

// Marks this class as a REST Controller (it will handle REST API requests)
@RestController
// Defines a base URL for all endpoints inside this controller (e.g., "/auth/register", "/auth/login")
@RequestMapping("/auth")
public class AuthController {
	
	// Declare AuthService as a dependency (this is your service layer where main auth logic lives)
	private final AuthService authService;

	// Constructor-based dependency injection ensures immutability and better testability
	@Autowired
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	/**
	 * ======================
	 *  REGISTER ENDPOINT
	 * ======================
	 * This endpoint handles user registration.
	 * - URL: POST /auth/register
	 * - Request Body: RegisterDto (contains username, email, password)
	 * - Response: String message ("User Registered Successfully" or an error message)
	 */
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterDto registerDto) {
	    // Pass the user details from client to the AuthService for registration logic
	    String response = authService.register(registerDto);

	    // Return the response message with HTTP 201 (Created)
	    return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	/**
	 * ======================
	 *  LOGIN ENDPOINT
	 * ======================
	 * This endpoint handles user login.
	 * - URL: POST /auth/login
	 * - Request Body: LoginDto (contains username/email and password)
	 * - Response: JwtAuthResponse (contains generated JWT token)
	 */
	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginDto loginDto) {
		// Call AuthService to perform authentication and generate JWT token
		JwtAuthResponse jwtAuthResponse = authService.Login(loginDto);
		
		// Create a response object to send token back to the frontend
		//JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
		//jwtAuthResponse.setAccessToken(token);
		
		// Return the JWT token inside response body with HTTP 200 (OK)
		return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
	}
}
