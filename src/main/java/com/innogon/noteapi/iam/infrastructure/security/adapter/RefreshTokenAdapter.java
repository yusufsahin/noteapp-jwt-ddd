package com.innogon.noteapi.iam.infrastructure.security.adapter;

import com.innogon.noteapi.iam.application.port.RefreshTokenPort;
import com.innogon.noteapi.iam.domain.model.RefreshToken;
import com.innogon.noteapi.iam.domain.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

/**
 * Adapter - Refresh Token Management
 * Implements refresh token creation, validation, and revocation
 */
@Component
@RequiredArgsConstructor
public class RefreshTokenAdapter implements RefreshTokenPort {
    
    private final RefreshTokenRepository refreshTokenRepository;
    
    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;
    
    @Override
    public String createRefreshToken(UUID userId) {
        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusSeconds(refreshTokenExpiration / 1000);
        
        RefreshToken refreshToken = new RefreshToken(token, userId, expiresAt);
        refreshTokenRepository.save(refreshToken);
        
        return token;
    }
    
    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }
    
    @Override
    public void revokeToken(String token) {
        refreshTokenRepository.findByToken(token)
            .ifPresent(rt -> {
                rt.revoke();
                refreshTokenRepository.save(rt);
            });
    }
    
    @Override
    public void revokeAllUserTokens(UUID userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }
}
