package com.example.todo_app.security;

import com.example.todo_app.entity.User;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.todo_app.repositroy.UserRepository;

//import lombok.AllArgsConstructor;

@Service // Marks this class as a Spring service component
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository; // Repository to access User data

    // Constructor-based dependency injection
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Load a user by username or email for authentication.
     * This method is used by Spring Security during login.
     */
    @Override
    public UserDetails loadUserByUsername(String usernameorEmail) throws UsernameNotFoundException {
        
        // Fetch user from DB by username or email
        User user = userRepository.findByUsernameOrEmail(usernameorEmail, usernameorEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User nor email exists"));

        // Convert user roles to Spring Security authorities
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName())) // Maps each role to a GrantedAuthority
                .collect(Collectors.toSet());

        // Return a Spring Security User object containing username, password, and authorities
        return new org.springframework.security.core.userdetails.User(
                usernameorEmail,      // Username or email
                user.getPassword(),   // Encoded password
                authorities           // Roles/authorities
        );
    }
}
