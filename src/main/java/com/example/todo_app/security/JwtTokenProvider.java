package com.example.todo_app.security;

import java.util.Date;
import java.security.Key;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component // Marks this as a Spring-managed bean to be injected where needed
public class JwtTokenProvider {

    @Value("${jwt.secret}") // Secret key from application.properties (Base64 encoded)
    private String jwtSecret;  
    
    @Value("${jwt.expiration}") // JWT expiration time in milliseconds
    private long jwtExpirationDate;

    /**
     * Generate JWT token for authenticated users
     * @param authentication Authentication object containing logged-in user info
     * @return JWT token as String
     */
    public String generateToken(Authentication authentication) {
        String username = authentication.getName(); // Get username from authentication object
        Date currentDate = new Date(); // Current timestamp
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate); // Expiration timestamp

        // Build JWT token
        String token = Jwts.builder()
                .setSubject(username)          // Set subject to username
                .setIssuedAt(new Date())       // Token issued date
                .setExpiration(expireDate)     // Token expiration date
                .signWith(Key(), SignatureAlgorithm.HS256) // Sign token using HMAC SHA-256
                .compact();                    // Build token as compact string
        
        return token;
    }

    /**
     * Convert secret string to Key object
     * @return Key used for signing/verifying JWT
     */
    private Key Key() {
        // Decode Base64-encoded secret and generate HMAC-SHA key
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }
    
    /**
     * Extract username from JWT token
     * @param token JWT token string
     * @return username contained in token
     */
    public String getUsername(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(Key())  // Set signing key for validation
                .build()
                .parseClaimsJws(token) // Parse the JWT token
                .getBody();            // Get the payload (claims)
        
        String username = claims.getSubject(); // Subject contains username
        return username;
    }
    
    /**
     * Validate JWT token
     * @param token JWT token string
     * @return true if token is valid; otherwise, an exception is thrown
     */
    public boolean validateToken(String token) {
        // Parse the token. Will throw exception if invalid or expired
        Jwts.parser()
            .setSigningKey(Key())
            .build()
            .parse(token);
        
        return true; // If parsing succeeds, token is valid
    }
}
