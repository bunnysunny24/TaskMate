package com.example.todo_app.security;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component // Marks this class as a Spring bean, allowing it to be injected into security configuration
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    /**
     * This method is triggered whenever an unauthorized user tries to access a protected resource.
     * It sends a 401 Unauthorized response to the client.
     *
     * @param request  The HttpServletRequest object
     * @param response The HttpServletResponse object
     * @param authException The exception thrown due to authentication failure
     */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException) throws IOException, ServletException {
        
        // Sends a 401 Unauthorized error with the exception message
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, authException.getMessage());
        
        // Explanation:
        // HttpServletResponse.SC_UNAUTHORIZED = 401
        // authException.getMessage() typically contains details about why authentication failed
        // e.g., "Full authentication is required to access this resource"
    }

}
