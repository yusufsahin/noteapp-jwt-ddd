package com.innogon.noteapi.notes.domain.model;

import java.time.Instant;

/**
 * Domain Event - Note Created
 */
public record NoteCreatedEvent(
    NoteId noteId,
    String title,
    String body,
    Instant occurredOn
) {
    public NoteCreatedEvent(NoteId noteId, String title, String body) {
        this(noteId, title, body, Instant.now());
    }
}
