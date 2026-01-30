package com.innogon.noteapi.notes.infrastructure.persistence;

import com.innogon.noteapi.notes.domain.model.Note;
import com.innogon.noteapi.notes.domain.model.NoteId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA Repository
 */
@Repository
public interface JpaNoteRepository extends JpaRepository<Note, NoteId> {
}
