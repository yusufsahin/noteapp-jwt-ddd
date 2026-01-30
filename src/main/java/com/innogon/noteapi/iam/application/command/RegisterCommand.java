package com.innogon.noteapi.iam.application.command;

/**
 * Command - Register
 */
public record RegisterCommand(
    String username,
    String email,
    String password,
    String firstname,
    String lastname,
    String phoneNumber,
    String picture
) {
}
