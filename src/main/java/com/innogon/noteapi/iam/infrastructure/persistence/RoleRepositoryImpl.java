package com.innogon.noteapi.iam.infrastructure.persistence;

import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Repository Implementation - Adapter for Role
 */
@Component
@RequiredArgsConstructor
public class RoleRepositoryImpl implements RoleRepository {
    
    private final JpaRoleRepository jpaRoleRepository;
    
    @Override
    public Role save(Role role) {
        return jpaRoleRepository.save(role);
    }
    
    @Override
    public Optional<Role> findById(Long id) {
        return jpaRoleRepository.findById(id);
    }
    
    @Override
    public Optional<Role> findByName(String name) {
        return jpaRoleRepository.findByName(name);
    }
    
    @Override
    public boolean existsByName(String name) {
        return jpaRoleRepository.existsByName(name);
    }
}
