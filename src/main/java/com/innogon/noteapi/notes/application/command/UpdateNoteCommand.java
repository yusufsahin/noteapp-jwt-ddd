package com.innogon.noteapi.notes.application.command;

/**
 * Command - Update Note
 */
public record UpdateNoteCommand(
    String noteId,
    String title,
    String body
) {
}
