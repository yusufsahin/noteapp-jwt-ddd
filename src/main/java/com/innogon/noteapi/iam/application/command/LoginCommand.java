package com.innogon.noteapi.iam.application.command;

/**
 * Command - Login
 */
public record LoginCommand(
    String username,
    String password
) {
}
