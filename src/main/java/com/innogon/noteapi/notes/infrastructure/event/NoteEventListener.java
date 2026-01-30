package com.innogon.noteapi.notes.infrastructure.event;

import com.innogon.noteapi.notes.domain.model.NoteCreatedEvent;
import com.innogon.noteapi.notes.domain.model.NoteDeletedEvent;
import com.innogon.noteapi.notes.domain.model.NoteUpdatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

/**
 * Domain Event Listener - Handles domain events
 */
@Component
@Slf4j
public class NoteEventListener {
    
    @ApplicationModuleListener
    public void on(NoteCreatedEvent event) {
        log.info("Note created: {} - {}", event.noteId(), event.title());
        // Additional logic like sending notifications, updating read models, etc.
    }
    
    @ApplicationModuleListener
    public void on(NoteUpdatedEvent event) {
        log.info("Note updated: {} - {}", event.noteId(), event.title());
        // Additional logic
    }
    
    @ApplicationModuleListener
    public void on(NoteDeletedEvent event) {
        log.info("Note deleted: {}", event.noteId());
        // Additional logic
    }
}
