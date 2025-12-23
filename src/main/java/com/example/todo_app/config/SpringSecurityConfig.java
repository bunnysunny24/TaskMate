package com.example.todo_app.config;

// ======= IMPORTS ======= //
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.todo_app.security.CustomUserDetailsService;
import com.example.todo_app.security.JwtAuthenticationEntryPoint;
import com.example.todo_app.security.JwtAuthenticationFilter;

// ===================================== //
// 🔐 SPRING SECURITY CONFIGURATION CLASS //
// ===================================== //
@Configuration // Marks this class as a configuration class for Spring (replaces XML-based config)
@EnableMethodSecurity // Enables method-level security like @PreAuthorize, @Secured, etc.
public class SpringSecurityConfig {
    
    // ================================
    // 🔹 Dependencies for JWT Security
    // ================================
    
    // Custom service to load user details (from DB)
    private CustomUserDetailsService customUserDetailsService;
    
    // Handles unauthorized access attempts (401 responses)
    private JwtAuthenticationEntryPoint authenticationEntryPoint;
    
    // Custom JWT filter that intercepts requests and validates tokens
    private JwtAuthenticationFilter authenticationFilter;
    
    // Constructor-based dependency injection for required security components
    public SpringSecurityConfig(
        CustomUserDetailsService customUserDetailsService,
        JwtAuthenticationEntryPoint authenticationEntryPoint,
        JwtAuthenticationFilter authenticationFilter
    ) {
        this.customUserDetailsService = customUserDetailsService;
        this.authenticationEntryPoint = authenticationEntryPoint;
        this.authenticationFilter = authenticationFilter;
    }

    // ======================================
    // 🔹 PasswordEncoder Bean Configuration
    // ======================================
    @Bean
    public static PasswordEncoder passwordEncoder() {
        // BCrypt is a strong hashing algorithm recommended by Spring Security
        return new BCryptPasswordEncoder();  
    }
    
    // ======================================
    // 🔹 SecurityFilterChain Bean Definition
    // ======================================
    // Defines how incoming HTTP requests are secured (authorization rules, filters, etc.)
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        // Disable CSRF (Cross-Site Request Forgery) — suitable for stateless REST APIs using JWT
        http.csrf(csrf -> csrf.disable());
        
        // Define authorization rules for requests
        http.authorizeHttpRequests((authorize) -> {
            
            // =============================
            // 🔸 Example (commented out): Restrict specific HTTP methods per role
            // =============================
            // authorize.requestMatchers(HttpMethod.POST,"todo/**").hasRole("ADMIN");
            // authorize.requestMatchers(HttpMethod.PUT,"todo/**").hasRole("ADMIN");
            // authorize.requestMatchers(HttpMethod.DELETE,"todo/**").hasRole("ADMIN");
            // authorize.requestMatchers(HttpMethod.GET,"todo/**").hasAnyRole("ADMIN", "USER");
            // authorize.requestMatchers(HttpMethod.PATCH,"todo/**").hasAnyRole("ADMIN", "USER");
            
            // =============================
            // 🔹 Permit requests to authentication endpoints (public)
            // =============================
            // Any URL starting with "/auth/" (like /auth/login, /auth/register)
            // is allowed without requiring authentication.
            authorize.requestMatchers("auth/**").permitAll(); 
            
            // =============================
            // 🔸 Require authentication for all other requests
            // =============================
            authorize.anyRequest().authenticated();
        })
        // Enable basic HTTP authentication (sends credentials via headers)
        // This is optional and mainly used for quick testing or fallback
        .httpBasic(Customizer.withDefaults()); 
        
        // ===================================
        // 🔹 Exception Handling Configuration
        // ===================================
        // If an unauthenticated user tries to access a protected endpoint,
        // the custom JwtAuthenticationEntryPoint handles the error response.
        http.exceptionHandling(exception -> 
            exception.authenticationEntryPoint(authenticationEntryPoint)
        );
        
        // ===================================
        // 🔹 Add JWT Filter Before UsernamePasswordAuthenticationFilter
        // ===================================
        // The JwtAuthenticationFilter checks the JWT token in the Authorization header
        // before the username/password-based authentication is processed.
        http.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        // ===================================
        // 🔹 Build and return the configured filter chain
        // ===================================
        return http.build();
    }
    
    // ======================================
    // 🔹 AuthenticationManager Bean
    // ======================================
    // The AuthenticationManager handles authentication logic,
    // delegating to AuthenticationProviders (like DaoAuthenticationProvider)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        // Fetch the AuthenticationManager from Spring's configuration
        return configuration.getAuthenticationManager();
    }
    
    // ======================================
    // 🔹 In-Memory User Configuration (Optional)
    // ======================================
    // You can uncomment this block to test without a database.
    // It creates hardcoded users in memory.
    //
    // @Bean
    // public UserDetailsService userDetailsService() {
    //     
    //     // Create a normal user
    //     UserDetails bhavashesh = User.builder()
    //             .username("bhavashesh")
    //             .password(passwordEncoder().encode("bhavashesh234"))
    //             .roles("USER") // Assign USER role
    //             .build();
    //
    //     // Create an admin user
    //     UserDetails admin = User.builder()
    //             .username("Admin")
    //             .password(passwordEncoder().encode("Admin123"))
    //             .roles("ADMIN") // Assign ADMIN role
    //             .build();
    //
    //     // Return the in-memory user manager
    //     return new InMemoryUserDetailsManager(bhavashesh, admin);
    // }
}
