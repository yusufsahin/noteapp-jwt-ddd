package com.innogon.noteapi.notes.domain.model;

import java.time.Instant;

/**
 * Domain Event - Note Deleted
 */
public record NoteDeletedEvent(
    NoteId noteId,
    Instant occurredOn
) {
    public NoteDeletedEvent(NoteId noteId) {
        this(noteId, Instant.now());
    }
}
