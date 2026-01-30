package com.innogon.noteapi.iam.application.handler;

import com.innogon.noteapi.iam.application.command.RegisterCommand;
import com.innogon.noteapi.iam.presentation.dto.AuthResponse;
import com.innogon.noteapi.iam.presentation.dto.UserResponse;
import com.innogon.noteapi.iam.application.port.IssueAccessTokenPort;
import com.innogon.noteapi.iam.application.port.PasswordEncoderPort;
import com.innogon.noteapi.iam.application.port.RefreshTokenPort;
import com.innogon.noteapi.iam.domain.exception.UserAlreadyExistsException;
import com.innogon.noteapi.iam.domain.model.Privilege;
import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.repository.RoleRepository;
import com.innogon.noteapi.iam.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Use Case - Register
 * Handles user registration with default ROLE_MEMBER assignment
 */
@Service
@RequiredArgsConstructor
@Transactional
public class RegisterUseCase {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoderPort passwordEncoderPort;
    private final IssueAccessTokenPort issueAccessTokenPort;
    private final RefreshTokenPort refreshTokenPort;
    
    public AuthResponse execute(RegisterCommand command) {
        // 1. Check if user already exists
        if (userRepository.existsByUsername(command.username())) {
            throw new UserAlreadyExistsException("username", command.username());
        }
        if (userRepository.existsByEmail(command.email())) {
            throw new UserAlreadyExistsException("email", command.email());
        }
        
        // 2. Encode password
        String passwordHash = passwordEncoderPort.encode(command.password());
        
        // 3. Create user
        User user = User.create(
            command.username(),
            command.email(),
            passwordHash,
            command.firstname(),
            command.lastname(),
            command.phoneNumber(),
            command.picture()
        );
        
        // 4. Assign default ROLE_MEMBER (best practice)
        Role memberRole = roleRepository.findByName("ROLE_MEMBER")
            .orElseThrow(() -> new IllegalStateException("Default role ROLE_MEMBER not found"));
        user.addRole(memberRole);
        
        // 5. Save user
        User savedUser = userRepository.save(user);
        
        // 6. Build role-privilege map for JWT
        Map<String, Set<String>> rolePrivileges = savedUser.getRoles().stream()
            .collect(Collectors.toMap(
                Role::getName,
                role -> role.getPrivileges().stream()
                    .map(Privilege::getName)
                    .collect(Collectors.toSet())
            ));
        
        // 7. Generate tokens
        String accessToken = issueAccessTokenPort.generateAccessToken(
            savedUser.getUsername(),
            rolePrivileges
        );
        String refreshToken = refreshTokenPort.createRefreshToken(savedUser.getId().value());
        
        return new AuthResponse(accessToken, refreshToken, UserResponse.fromDomain(savedUser));
    }
}
