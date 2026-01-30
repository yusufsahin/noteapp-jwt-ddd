package com.innogon.noteapi.iam.presentation.dto;

import com.innogon.noteapi.iam.domain.model.User;

/**
 * DTO - User Response
 */
public record UserResponse(
    String id,
    String username,
    String email,
    String firstname,
    String lastname,
    String phoneNumber,
    String picture
) {
    
    public static UserResponse fromDomain(User user) {
        return new UserResponse(
            user.getId().toString(),
            user.getUsername(),
            user.getEmail(),
            user.getFirstname(),
            user.getLastname(),
            user.getPhoneNumber(),
            user.getPicture()
        );
    }
}
