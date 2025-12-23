package com.example.todo_app.service.impl;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.todo_app.dto.JwtAuthResponse;
import com.example.todo_app.dto.LoginDto;
import com.example.todo_app.dto.RegisterDto;
import com.example.todo_app.entity.Role;
import com.example.todo_app.entity.User;
import com.example.todo_app.exception.TodoApiException;
import com.example.todo_app.repositroy.RoleRepository;
import com.example.todo_app.repositroy.UserRepository;
import com.example.todo_app.security.JwtTokenProvider;
import com.example.todo_app.service.AuthService;

@Service // Marks this class as a Spring service for dependency injection
public class AuthServceImpl implements AuthService {

    private UserRepository userRepository; // Repository for User entity (CRUD operations)
    private RoleRepository roleRepository; // Repository for Role entity
    private PasswordEncoder passwordEncoder; // Used to encode passwords
    private AuthenticationManager authenticationManager; // Used for authentication during login
    private JwtTokenProvider jwtTokenProvider;
    
    // Constructor-based dependency injection
    public AuthServceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public String register(RegisterDto registerDto) {
        // Check if username already exists
        if (userRepository.existsByUsername(registerDto.getUsername())) {
            throw new TodoApiException(HttpStatus.BAD_REQUEST, "Username already exists");
        }

        // Check if email already exists
        if (userRepository.existsByEmail(registerDto.getEmail())) {
            throw new TodoApiException(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        // Create a new User entity
        User user = new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());
        // Encode the password before saving
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        // Assign default role (ROLE_USER)
        Set<Role> roles = new HashSet<>();
        Role userRole = roleRepository.findByName("ROLE_USER"); // Fetch role from DB
        roles.add(userRole);
        user.setRoles(roles);

        // Save user to the database
        userRepository.save(user);

        return "User registered successfully";
    }

    @Override
    public JwtAuthResponse Login(LoginDto loginDto) {
        // Authenticate the user using username/email and password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsernameOrEmail(), // Username or email
                        loginDto.getPassword()        // Raw password (will be checked against encoded password)
                )
        );

        // Set authentication in security context (required for Spring Security)
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtTokenProvider.generateToken(authentication);
        
        Optional<User> userOptional = userRepository.findByUsernameOrEmail(loginDto.getUsernameOrEmail(), loginDto.getUsernameOrEmail());
        // Typically, here you would generate a JWT token and return it
        String role = null;
        if(userOptional.isPresent()) {
        	User loggedInUser = userOptional.get();
        	Optional<Role> OptionalRole = loggedInUser.getRoles().stream().findFirst();
        	
        	if(OptionalRole.isPresent()) {
        		Role userRole = OptionalRole.get();
        		role = userRole.getName();
        	}
        }
        
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setRole(role);
        jwtAuthResponse.setAccessToken(token);
        return jwtAuthResponse;
    }
}
