package com.innogon.noteapi.iam.application.port;

import com.innogon.noteapi.iam.domain.model.User;

import java.util.Optional;

/**
 * Port - Load User by Username
 * Infrastructure will implement this to load user with roles and privileges
 */
public interface LoadUserByUsernamePort {
    
    /**
     * Load user by username with all roles and privileges
     * @param username Username
     * @return User with roles and privileges loaded
     */
    Optional<User> loadByUsername(String username);
}
