package com.innogon.noteapi.iam.application.handler;

import com.innogon.noteapi.iam.application.command.LoginCommand;
import com.innogon.noteapi.iam.presentation.dto.AuthResponse;
import com.innogon.noteapi.iam.presentation.dto.UserResponse;
import com.innogon.noteapi.iam.application.port.*;
import com.innogon.noteapi.iam.domain.exception.InvalidCredentialsException;
import com.innogon.noteapi.iam.domain.exception.UserNotFoundException;
import com.innogon.noteapi.iam.domain.model.Privilege;
import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.model.UserLoggedInEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Use Case - Login
 * Handles user authentication and token generation
 */
@Service
@RequiredArgsConstructor
@Transactional
public class LoginUseCase {
    
    private final LoadUserByUsernamePort loadUserPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final IssueAccessTokenPort issueAccessTokenPort;
    private final RefreshTokenPort refreshTokenPort;
    
    public AuthResponse execute(LoginCommand command) {
        // 1. Load user with roles and privileges
        User user = loadUserPort.loadByUsername(command.username())
            .orElseThrow(() -> new UserNotFoundException(command.username()));
        
        // 2. Validate password
        if (!passwordEncoderPort.matches(command.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }
        
        // 3. Check account status
        if (!user.isEnabled()) {
            throw new InvalidCredentialsException("Account is disabled");
        }
        if (!user.isAccountNonLocked()) {
            throw new InvalidCredentialsException("Account is locked");
        }
        
        // 4. Build role-privilege map for JWT
        Map<String, Set<String>> rolePrivileges = user.getRoles().stream()
            .collect(Collectors.toMap(
                Role::getName,
                role -> role.getPrivileges().stream()
                    .map(Privilege::getName)
                    .collect(Collectors.toSet())
            ));
        
        // 5. Generate tokens
        String accessToken = issueAccessTokenPort.generateAccessToken(
            user.getUsername(), 
            rolePrivileges
        );
        String refreshToken = refreshTokenPort.createRefreshToken(user.getId().value());
        
        // 6. Publish domain event
        user.publishDomainEvent(new UserLoggedInEvent(user.getId(), user.getUsername()));
        
        return new AuthResponse(accessToken, refreshToken, UserResponse.fromDomain(user));
    }
}
