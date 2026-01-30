package com.innogon.noteapi.iam.application.command;

/**
 * Command - Refresh Token
 */
public record RefreshTokenCommand(
    String refreshToken
) {
}
