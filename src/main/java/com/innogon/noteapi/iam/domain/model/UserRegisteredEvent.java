package com.innogon.noteapi.iam.domain.model;

import java.time.Instant;

/**
 * Domain Event - User Registered
 */
public record UserRegisteredEvent(
    UserId userId,
    String username,
    String email,
    Instant occurredOn
) {
    public UserRegisteredEvent(UserId userId, String username, String email) {
        this(userId, username, email, Instant.now());
    }
}
