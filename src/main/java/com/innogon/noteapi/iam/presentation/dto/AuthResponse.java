package com.innogon.noteapi.iam.presentation.dto;

/**
 * DTO - Auth Response (Login/Register/Refresh)
 */
public record AuthResponse(
    String accessToken,
    String refreshToken,
    UserResponse user
) {
}
