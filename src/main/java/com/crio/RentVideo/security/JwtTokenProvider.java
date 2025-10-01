package com.crio.RentVideo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // Set token validity to 1 hour (adjust as needed)
    private static final long JWT_EXPIRATION_MS = 3600000;

    // Strong key for HS512 (must be >= 512 bits)
    private final Key key;

    public JwtTokenProvider() {
        // Generates a strong random key suitable for HS512
        this.key = Keys.secretKeyFor(SignatureAlgorithm.HS512);
        // Alternatively, you can load a Base64-encoded key from application.properties
    }

    // Generate token for userId
    public String generateToken(Long userId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + JWT_EXPIRATION_MS);

        return Jwts.builder()
                .setSubject(String.valueOf(userId))
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    // Parse token and get userId
    public Long getUserIdFromJWT(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return Long.parseLong(claims.getSubject());
    }

    // Optional: validate token
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            System.out.println("Invalid JWT: " + ex.getMessage());
        }
        return false;
    }
}
