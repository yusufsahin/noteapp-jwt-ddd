package com.innogon.noteapi.notes.application.handler;

import com.innogon.noteapi.notes.application.command.CreateNoteCommand;
import com.innogon.noteapi.notes.application.command.DeleteNoteCommand;
import com.innogon.noteapi.notes.application.command.UpdateNoteCommand;
import com.innogon.noteapi.notes.domain.exception.NoteNotFoundException;
import com.innogon.noteapi.notes.domain.model.Note;
import com.innogon.noteapi.notes.domain.model.NoteId;
import com.innogon.noteapi.notes.domain.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Command Handler - Handles all write operations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class NoteCommandHandler {
    
    private final NoteRepository noteRepository;
    
    public NoteId handle(CreateNoteCommand command) {
        Note note = Note.create(command.title(), command.body());
        Note savedNote = noteRepository.save(note);
        return savedNote.getId();
    }
    
    public void handle(UpdateNoteCommand command) {
        NoteId noteId = NoteId.of(command.noteId());
        Note note = noteRepository.findById(noteId)
            .orElseThrow(() -> new NoteNotFoundException(noteId));
        
        note.updateContent(command.title(), command.body());
        noteRepository.save(note);
    }
    
    public void handle(DeleteNoteCommand command) {
        NoteId noteId = NoteId.of(command.noteId());
        Note note = noteRepository.findById(noteId)
            .orElseThrow(() -> new NoteNotFoundException(noteId));
        
        note.delete();
        noteRepository.delete(note);
    }
}
