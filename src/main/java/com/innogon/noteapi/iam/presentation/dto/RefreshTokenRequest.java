package com.innogon.noteapi.iam.presentation.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO - Refresh Token Request
 */
public record RefreshTokenRequest(
    @NotBlank(message = "Refresh token is required")
    String refreshToken
) {
}
