package com.innogon.noteapi.notes.application.command;

/**
 * Command - Delete Note
 */
public record DeleteNoteCommand(
    String noteId
) {
}
