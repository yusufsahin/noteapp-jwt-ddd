package com.innogon.noteapi.notes.domain.exception;

import com.innogon.noteapi.notes.domain.model.NoteId;

/**
 * Domain Exception - Note not found
 */
public class NoteNotFoundException extends RuntimeException {
    
    public NoteNotFoundException(NoteId noteId) {
        super("Note not found with id: " + noteId);
    }
}
