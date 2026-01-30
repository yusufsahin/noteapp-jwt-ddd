package com.innogon.noteapi.iam.domain.exception;

/**
 * Domain Exception - Invalid refresh token
 */
public class InvalidRefreshTokenException extends RuntimeException {
    
    public InvalidRefreshTokenException() {
        super("Invalid or expired refresh token");
    }
    
    public InvalidRefreshTokenException(String message) {
        super(message);
    }
}
