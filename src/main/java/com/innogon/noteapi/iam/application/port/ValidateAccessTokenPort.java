package com.innogon.noteapi.iam.application.port;

/**
 * Port - Validate Access Token
 * Infrastructure will implement JWT validation
 */
public interface ValidateAccessTokenPort {
    
    /**
     * Validate if token is valid (signature, expiry, format)
     * @param token JWT token string
     * @return true if valid
     */
    boolean isValid(String token);
    
    /**
     * Extract username from token
     * @param token JWT token string
     * @return username (sub claim)
     */
    String extractUsername(String token);
}
