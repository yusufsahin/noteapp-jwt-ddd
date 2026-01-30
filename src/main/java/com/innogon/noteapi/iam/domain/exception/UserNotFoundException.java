package com.innogon.noteapi.iam.domain.exception;

/**
 * Domain Exception - User not found
 */
public class UserNotFoundException extends RuntimeException {
    
    public UserNotFoundException(String identifier) {
        super("User not found: " + identifier);
    }
}
