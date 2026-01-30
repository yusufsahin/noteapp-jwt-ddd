package com.innogon.noteapi.iam.infrastructure.persistence;

import com.innogon.noteapi.iam.application.port.LoadUserByUsernamePort;
import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.model.UserId;
import com.innogon.noteapi.iam.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Repository Implementation - Adapter between Domain and Infrastructure
 * Also implements LoadUserByUsernamePort for application layer
 */
@Component
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository, LoadUserByUsernamePort {
    
    private final JpaUserRepository jpaUserRepository;
    
    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }
    
    @Override
    public Optional<User> findById(UserId userId) {
        return jpaUserRepository.findById(userId);
    }
    
    @Override
    public Optional<User> findByUsername(String username) {
        return jpaUserRepository.findByUsernameWithRolesAndPrivileges(username);
    }
    
    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email);
    }
    
    @Override
    public boolean existsByUsername(String username) {
        return jpaUserRepository.existsByUsername(username);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }
    
    @Override
    public void delete(User user) {
        jpaUserRepository.delete(user);
    }
    
    // LoadUserByUsernamePort implementation
    @Override
    public Optional<User> loadByUsername(String username) {
        return findByUsername(username);
    }
}
