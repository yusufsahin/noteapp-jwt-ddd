package com.innogon.noteapi.iam.application.port;

import com.innogon.noteapi.iam.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

/**
 * Port - Refresh Token Management
 * Infrastructure will implement token creation, validation, and revocation
 */
public interface RefreshTokenPort {
    
    /**
     * Create new refresh token for user
     * @param userId User ID
     * @return Token string
     */
    String createRefreshToken(UUID userId);
    
    /**
     * Find refresh token by token string
     * @param token Token string
     * @return RefreshToken if found
     */
    Optional<RefreshToken> findByToken(String token);
    
    /**
     * Revoke refresh token (strict rotation policy)
     * @param token Token string
     */
    void revokeToken(String token);
    
    /**
     * Delete all refresh tokens for user
     * @param userId User ID
     */
    void revokeAllUserTokens(UUID userId);
}
