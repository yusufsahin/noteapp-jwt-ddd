package com.innogon.noteapi.iam.domain.repository;

import com.innogon.noteapi.iam.domain.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for RefreshToken entity
 */
public interface RefreshTokenRepository {
    
    RefreshToken save(RefreshToken refreshToken);
    
    Optional<RefreshToken> findByToken(String token);
    
    void deleteByUserId(UUID userId);
    
    void deleteByToken(String token);
}
