package com.innogon.noteapi.notes.domain.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.time.LocalDateTime;

/**
 * Aggregate Root - Note Entity
 */
@Entity
@Table(name = "notes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Note extends AbstractAggregateRoot<Note> {
    
    @EmbeddedId
    private NoteId id;
    
    @Embedded
    private NoteContent content;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @Version
    private Long version;
    
    private Note(NoteId id, NoteContent content) {
        this.id = id;
        this.content = content;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        
        // Register domain event
        registerEvent(new NoteCreatedEvent(this.id, content.title(), content.body()));
    }
    
    public static Note create(String title, String body) {
        NoteId noteId = NoteId.generate();
        NoteContent content = new NoteContent(title, body);
        return new Note(noteId, content);
    }
    
    public void updateContent(String newTitle, String newBody) {
        this.content = new NoteContent(newTitle, newBody);
        this.updatedAt = LocalDateTime.now();
        
        // Register domain event
        registerEvent(new NoteUpdatedEvent(this.id, newTitle, newBody));
    }
    
    public void delete() {
        // Register domain event
        registerEvent(new NoteDeletedEvent(this.id));
    }
}
