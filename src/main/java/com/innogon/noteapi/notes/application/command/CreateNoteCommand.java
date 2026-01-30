package com.innogon.noteapi.notes.application.command;

/**
 * Command - Create Note
 */
public record CreateNoteCommand(
    String title,
    String body
) {
}
