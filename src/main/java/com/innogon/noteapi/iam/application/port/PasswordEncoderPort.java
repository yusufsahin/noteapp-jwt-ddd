package com.innogon.noteapi.iam.application.port;

/**
 * Port - Password Encoder
 * Infrastructure will implement BCrypt password encoding
 */
public interface PasswordEncoderPort {
    
    /**
     * Encode raw password
     * @param rawPassword Plain text password
     * @return Encoded password hash
     */
    String encode(String rawPassword);
    
    /**
     * Check if raw password matches encoded password
     * @param rawPassword Plain text password
     * @param encodedPassword Encoded password hash
     * @return true if matches
     */
    boolean matches(String rawPassword, String encodedPassword);
}
