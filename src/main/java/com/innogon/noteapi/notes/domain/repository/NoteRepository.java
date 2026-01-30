package com.innogon.noteapi.notes.domain.repository;

import com.innogon.noteapi.notes.domain.model.Note;
import com.innogon.noteapi.notes.domain.model.NoteId;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Note aggregate
 */
public interface NoteRepository {
    
    Note save(Note note);
    
    Optional<Note> findById(NoteId noteId);
    
    List<Note> findAll();
    
    void delete(Note note);
    
    boolean existsById(NoteId noteId);
}
