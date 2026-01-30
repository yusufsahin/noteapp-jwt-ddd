package com.innogon.noteapi.notes.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

/**
 * Value Object representing Note content
 */
@Embeddable
public record NoteContent(
    @Column(nullable = false, length = 200)
    String title,
    
    @Column(columnDefinition = "TEXT")
    String body
) {
    
    public NoteContent {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Note title cannot be empty");
        }
        if (title.length() > 200) {
            throw new IllegalArgumentException("Note title cannot exceed 200 characters");
        }
    }
}
