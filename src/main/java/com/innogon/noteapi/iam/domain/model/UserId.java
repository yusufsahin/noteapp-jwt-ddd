package com.innogon.noteapi.iam.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.UUID;

/**
 * Value Object representing User identifier
 */
@Embeddable
public record UserId(
    @Column(name = "user_id", nullable = false)
    UUID value
) implements Serializable {
    
    public UserId {
        if (value == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
    }
    
    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }
    
    public static UserId of(String value) {
        return new UserId(UUID.fromString(value));
    }
    
    public static UserId of(UUID value) {
        return new UserId(value);
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}
