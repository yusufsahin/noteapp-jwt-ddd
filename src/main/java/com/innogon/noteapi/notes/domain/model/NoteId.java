package com.innogon.noteapi.notes.domain.model;

import java.io.Serializable;
import java.util.UUID;

/**
 * Value Object representing Note identifier
 */
public record NoteId(UUID value) implements Serializable {
    
    public NoteId {
        if (value == null) {
            throw new IllegalArgumentException("Note ID cannot be null");
        }
    }
    
    public static NoteId generate() {
        return new NoteId(UUID.randomUUID());
    }
    
    public static NoteId of(String value) {
        return new NoteId(UUID.fromString(value));
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}
