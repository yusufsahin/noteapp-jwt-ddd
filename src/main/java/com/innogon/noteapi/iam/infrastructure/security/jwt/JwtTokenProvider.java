package com.innogon.noteapi.iam.infrastructure.security.jwt;

import com.innogon.noteapi.iam.application.port.IssueAccessTokenPort;
import com.innogon.noteapi.iam.application.port.ResolveAuthoritiesFromTokenPort;
import com.innogon.noteapi.iam.application.port.ValidateAccessTokenPort;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * JWT Token Provider
 * Implements JWT generation, validation, and parsing with structured authorities
 * Claim structure: {sub, authorities: [{role, privileges[]}]}
 */
@Component
@Slf4j
public class JwtTokenProvider implements IssueAccessTokenPort, ValidateAccessTokenPort, ResolveAuthoritiesFromTokenPort {
    
    private final SecretKey signingKey;
    private final long accessTokenExpiration;
    
    public JwtTokenProvider(
        @Value("${jwt.secret}") String secret,
        @Value("${jwt.access-token-expiration}") long accessTokenExpiration
    ) {
        // Ensure key is at least 256 bits (32 bytes) for HMAC-SHA256
        if (secret.length() < 32) {
            throw new IllegalArgumentException("JWT signing key must be at least 32 characters (256 bits)");
        }
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpiration = accessTokenExpiration;
    }
    
    @Override
    public String generateAccessToken(String username, Map<String, Set<String>> rolePrivileges) {
        // Build authorities list: [{role: "ROLE_ADMIN", privileges: ["READ_PRIVILEGE", ...]}, ...]
        List<Map<String, Object>> authorities = rolePrivileges.entrySet().stream()
            .map(entry -> {
                Map<String, Object> authority = new HashMap<>();
                authority.put("role", entry.getKey());
                authority.put("privileges", new ArrayList<>(entry.getValue()));
                return authority;
            })
            .toList();
        
        return Jwts.builder()
            .setSubject(username)
            .claim("authorities", authorities)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
            .signWith(signingKey, SignatureAlgorithm.HS256)
            .compact();
    }
    
    @Override
    public boolean isValid(String token) {
        try {
            Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            log.debug("Invalid JWT token: {}", e.getMessage());
            return false;
        }
    }
    
    @Override
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
    
    @Override
    public List<GrantedAuthority> extractAuthorities(String token) {
        Claims claims = extractAllClaims(token);
        
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> authList = claims.get("authorities", List.class);
        
        if (authList == null || authList.isEmpty()) {
            return List.of();
        }
        
        // Flatten role-privilege structure to GrantedAuthority list
        return authList.stream()
            .flatMap(auth -> {
                String role = (String) auth.get("role");
                @SuppressWarnings("unchecked")
                List<String> privileges = (List<String>) auth.get("privileges");
                
                List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
                
                // Add role
                if (role != null) {
                    grantedAuthorities.add(new SimpleGrantedAuthority(role));
                }
                
                // Add privileges (null-safe)
                if (privileges != null) {
                    privileges.forEach(priv -> 
                        grantedAuthorities.add(new SimpleGrantedAuthority(priv))
                    );
                }
                
                return grantedAuthorities.stream();
            })
            .distinct()  // Deduplicate privileges that appear in multiple roles
            .collect(Collectors.toList());
    }
    
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }
}
