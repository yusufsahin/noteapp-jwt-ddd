package com.innogon.noteapi.notes.application.dto;

import com.innogon.noteapi.notes.domain.model.Note;

import java.time.LocalDateTime;

/**
 * DTO - Note Response
 */
public record NoteResponse(
    String id,
    String title,
    String body,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    
    public static NoteResponse fromDomain(Note note) {
        return new NoteResponse(
            note.getId().toString(),
            note.getContent().title(),
            note.getContent().body(),
            note.getCreatedAt(),
            note.getUpdatedAt()
        );
    }
}
