package com.innogon.noteapi.notes.infrastructure.persistence;

import com.innogon.noteapi.notes.domain.model.Note;
import com.innogon.noteapi.notes.domain.model.NoteId;
import com.innogon.noteapi.notes.domain.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Repository Implementation - Adapter between Domain and Infrastructure
 */
@Component
@RequiredArgsConstructor
public class NoteRepositoryImpl implements NoteRepository {
    
    private final JpaNoteRepository jpaNoteRepository;
    
    @Override
    public Note save(Note note) {
        return jpaNoteRepository.save(note);
    }
    
    @Override
    public Optional<Note> findById(NoteId noteId) {
        return jpaNoteRepository.findById(noteId);
    }
    
    @Override
    public List<Note> findAll() {
        return jpaNoteRepository.findAll();
    }
    
    @Override
    public void delete(Note note) {
        jpaNoteRepository.delete(note);
    }
    
    @Override
    public boolean existsById(NoteId noteId) {
        return jpaNoteRepository.existsById(noteId);
    }
}
