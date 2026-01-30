package com.innogon.noteapi.iam.domain.repository;

import com.innogon.noteapi.iam.domain.model.Role;

import java.util.Optional;

/**
 * Repository interface for Role entity
 */
public interface RoleRepository {
    
    Role save(Role role);
    
    Optional<Role> findById(Long id);
    
    Optional<Role> findByName(String name);
    
    boolean existsByName(String name);
}
