package com.example.todo_app.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component // Marks this class as a Spring bean to be registered in the filter chain
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private JwtTokenProvider jwtTokenProvider; // Handles JWT token generation/validation
    private UserDetailsService userDetailsService; // Loads user details from DB

    // Constructor-based dependency injection
    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider, UserDetailsService userDetailsService) {
        super();
        this.jwtTokenProvider = jwtTokenProvider;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Filter method that executes once per request.
     * Checks for JWT in the Authorization header, validates it,
     * and sets authentication in the Spring Security context if valid.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
            HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Extract token from request header
        String token = getTokenFromRequest(request);

        // If token is present and valid
        if (StringUtils.hasText(token) && jwtTokenProvider.validateToken(token)) {

            // Extract username from JWT
            String username = jwtTokenProvider.getUsername(token);

            // Load user details from database
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Create authentication object for Spring Security context
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                    userDetails,               // Principal (user details)
                    null,                      // Credentials are null because JWT is already validated
                    userDetails.getAuthorities() // Authorities/roles of the user
            );

            // Set additional details (like IP address, session info)
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            // Set authentication in SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }

        // Continue the filter chain
        filterChain.doFilter(request, response);
    }

    /**
     * Extract JWT token from the Authorization header
     * @param request HttpServletRequest
     * @return JWT token string (without "Bearer ") or null if not present
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");

        // Check if header is present and starts with "Bearer "
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Remove "Bearer " prefix
        }

        return null; // No token found
    }
}
