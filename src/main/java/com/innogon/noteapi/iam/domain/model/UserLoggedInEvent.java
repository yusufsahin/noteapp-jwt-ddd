package com.innogon.noteapi.iam.domain.model;

import java.time.Instant;

/**
 * Domain Event - User Logged In
 */
public record UserLoggedInEvent(
    UserId userId,
    String username,
    Instant occurredOn
) {
    public UserLoggedInEvent(UserId userId, String username) {
        this(userId, username, Instant.now());
    }
}
