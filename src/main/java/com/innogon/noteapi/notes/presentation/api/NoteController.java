package com.innogon.noteapi.notes.presentation.api;

import com.innogon.noteapi.notes.application.command.CreateNoteCommand;
import com.innogon.noteapi.notes.application.command.DeleteNoteCommand;
import com.innogon.noteapi.notes.application.command.UpdateNoteCommand;
import com.innogon.noteapi.notes.application.dto.CreateNoteRequest;
import com.innogon.noteapi.notes.application.dto.NoteResponse;
import com.innogon.noteapi.notes.application.dto.UpdateNoteRequest;
import com.innogon.noteapi.notes.application.handler.NoteCommandHandler;
import com.innogon.noteapi.notes.application.handler.NoteQueryHandler;
import com.innogon.noteapi.notes.application.query.GetAllNotesQuery;
import com.innogon.noteapi.notes.application.query.GetNoteQuery;
import com.innogon.noteapi.notes.domain.model.NoteId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST Controller - Note API endpoints
 * Requires authentication for all operations
 */
@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ROLE_MEMBER')")
public class NoteController {
    
    private final NoteCommandHandler commandHandler;
    private final NoteQueryHandler queryHandler;
    
    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@Valid @RequestBody CreateNoteRequest request) {
        CreateNoteCommand command = new CreateNoteCommand(request.title(), request.body());
        NoteId noteId = commandHandler.handle(command);
        
        NoteResponse response = queryHandler.handle(new GetNoteQuery(noteId.toString()));
        return ResponseEntity.created(URI.create("/api/notes/" + noteId))
            .body(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> getNote(@PathVariable String id) {
        GetNoteQuery query = new GetNoteQuery(id);
        NoteResponse response = queryHandler.handle(query);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<NoteResponse>> getAllNotes() {
        GetAllNotesQuery query = new GetAllNotesQuery();
        List<NoteResponse> response = queryHandler.handle(query);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(
            @PathVariable String id,
            @Valid @RequestBody UpdateNoteRequest request) {
        UpdateNoteCommand command = new UpdateNoteCommand(id, request.title(), request.body());
        commandHandler.handle(command);
        
        NoteResponse response = queryHandler.handle(new GetNoteQuery(id));
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_PRIVILEGE')")
    public ResponseEntity<Void> deleteNote(@PathVariable String id) {
        DeleteNoteCommand command = new DeleteNoteCommand(id);
        commandHandler.handle(command);
        return ResponseEntity.noContent().build();
    }
}
