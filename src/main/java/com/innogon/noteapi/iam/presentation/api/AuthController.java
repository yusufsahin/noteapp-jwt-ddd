package com.innogon.noteapi.iam.presentation.api;

import com.innogon.noteapi.iam.application.command.LoginCommand;
import com.innogon.noteapi.iam.application.command.RefreshTokenCommand;
import com.innogon.noteapi.iam.application.command.RegisterCommand;
import com.innogon.noteapi.iam.presentation.dto.*;
import com.innogon.noteapi.iam.application.handler.LoginUseCase;
import com.innogon.noteapi.iam.application.handler.RefreshTokenUseCase;
import com.innogon.noteapi.iam.application.handler.RegisterUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller - Authentication API endpoints
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final LoginUseCase loginUseCase;
    private final RegisterUseCase registerUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginCommand command = new LoginCommand(request.username(), request.password());
        AuthResponse response = loginUseCase.execute(command);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        RegisterCommand command = new RegisterCommand(
            request.username(),
            request.email(),
            request.password(),
            request.firstname(),
            request.lastname(),
            request.phoneNumber(),
            request.picture()
        );
        AuthResponse response = registerUseCase.execute(command);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        RefreshTokenCommand command = new RefreshTokenCommand(request.refreshToken());
        AuthResponse response = refreshTokenUseCase.execute(command);
        return ResponseEntity.ok(response);
    }
}
