package com.innogon.noteapi.notes.application.handler;

import com.innogon.noteapi.notes.application.dto.NoteResponse;
import com.innogon.noteapi.notes.application.query.GetAllNotesQuery;
import com.innogon.noteapi.notes.application.query.GetNoteQuery;
import com.innogon.noteapi.notes.domain.exception.NoteNotFoundException;
import com.innogon.noteapi.notes.domain.model.Note;
import com.innogon.noteapi.notes.domain.model.NoteId;
import com.innogon.noteapi.notes.domain.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Query Handler - Handles all read operations
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NoteQueryHandler {
    
    private final NoteRepository noteRepository;
    
    public NoteResponse handle(GetNoteQuery query) {
        NoteId noteId = NoteId.of(query.noteId());
        Note note = noteRepository.findById(noteId)
            .orElseThrow(() -> new NoteNotFoundException(noteId));
        
        return NoteResponse.fromDomain(note);
    }
    
    public List<NoteResponse> handle(GetAllNotesQuery query) {
        return noteRepository.findAll()
            .stream()
            .map(NoteResponse::fromDomain)
            .toList();
    }
}
