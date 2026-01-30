package com.innogon.noteapi.iam.domain.repository;

import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.model.UserId;

import java.util.Optional;

/**
 * Repository interface for User aggregate
 */
public interface UserRepository {
    
    User save(User user);
    
    Optional<User> findById(UserId userId);
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    void delete(User user);
}
