package com.innogon.noteapi.iam.infrastructure.persistence;

import com.innogon.noteapi.iam.domain.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Spring Data JPA Repository for RefreshToken
 */
@Repository
public interface JpaRefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    
    Optional<RefreshToken> findByToken(String token);
    
    void deleteByUserId(UUID userId);
    
    void deleteByToken(String token);
}
