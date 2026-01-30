package com.innogon.noteapi.iam.infrastructure.persistence;

import com.innogon.noteapi.iam.domain.model.User;
import com.innogon.noteapi.iam.domain.model.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Repository for User
 */
@Repository
public interface JpaUserRepository extends JpaRepository<User, UserId> {
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles r LEFT JOIN FETCH r.privileges WHERE u.username = :username")
    Optional<User> findByUsernameWithRolesAndPrivileges(@Param("username") String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}
