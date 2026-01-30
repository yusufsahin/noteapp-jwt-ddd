package com.innogon.noteapi.iam.domain.model;

import java.time.Instant;

/**
 * Domain Event - User Password Changed
 */
public record UserPasswordChangedEvent(
    UserId userId,
    Instant occurredOn
) {
    public UserPasswordChangedEvent(UserId userId) {
        this(userId, Instant.now());
    }
}
