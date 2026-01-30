package com.innogon.noteapi.notes.domain.model;

import java.time.Instant;

/**
 * Domain Event - Note Updated
 */
public record NoteUpdatedEvent(
    NoteId noteId,
    String title,
    String body,
    Instant occurredOn
) {
    public NoteUpdatedEvent(NoteId noteId, String title, String body) {
        this(noteId, title, body, Instant.now());
    }
}
