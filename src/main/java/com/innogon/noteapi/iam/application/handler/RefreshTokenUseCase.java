package com.innogon.noteapi.iam.application.handler;

import com.innogon.noteapi.iam.application.command.RefreshTokenCommand;
import com.innogon.noteapi.iam.presentation.dto.AuthResponse;
import com.innogon.noteapi.iam.presentation.dto.UserResponse;
import com.innogon.noteapi.iam.application.port.IssueAccessTokenPort;
import com.innogon.noteapi.iam.application.port.LoadUserByUsernamePort;
import com.innogon.noteapi.iam.application.port.RefreshTokenPort;
import com.innogon.noteapi.iam.domain.exception.InvalidRefreshTokenException;
import com.innogon.noteapi.iam.domain.exception.UserNotFoundException;
import com.innogon.noteapi.iam.domain.model.Privilege;
import com.innogon.noteapi.iam.domain.model.RefreshToken;
import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Use Case - Refresh Token
 * Handles token refresh with strict rotation policy
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenUseCase {
    
    private final RefreshTokenPort refreshTokenPort;
    private final UserRepository userRepository;
    private final IssueAccessTokenPort issueAccessTokenPort;
    
    public AuthResponse execute(RefreshTokenCommand command) {
        // 1. Find and validate refresh token
        RefreshToken refreshToken = refreshTokenPort.findByToken(command.refreshToken())
            .orElseThrow(() -> new InvalidRefreshTokenException("Token not found"));
        
        if (!refreshToken.isValid()) {
            throw new InvalidRefreshTokenException("Token is expired or revoked");
        }
        
        // 2. Load user
        User user = userRepository.findById(com.innogon.noteapi.iam.domain.model.UserId.of(refreshToken.getUserId()))
            .orElseThrow(() -> new UserNotFoundException(refreshToken.getUserId().toString()));
        
        // 3. Revoke old refresh token (strict rotation policy)
        refreshTokenPort.revokeToken(command.refreshToken());
        
        // 4. Build role-privilege map for JWT
        Map<String, Set<String>> rolePrivileges = user.getRoles().stream()
            .collect(Collectors.toMap(
                Role::getName,
                role -> role.getPrivileges().stream()
                    .map(Privilege::getName)
                    .collect(Collectors.toSet())
            ));
        
        // 5. Generate new tokens
        String newAccessToken = issueAccessTokenPort.generateAccessToken(
            user.getUsername(),
            rolePrivileges
        );
        String newRefreshToken = refreshTokenPort.createRefreshToken(user.getId().value());
        
        return new AuthResponse(newAccessToken, newRefreshToken, UserResponse.fromDomain(user));
    }
}
