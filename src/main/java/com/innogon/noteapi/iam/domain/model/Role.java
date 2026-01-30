package com.innogon.noteapi.iam.domain.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

/**
 * Entity - Role
 * Represents a user role with associated privileges
 */
@Entity
@Table(name = "roles")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String name;
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "role_privileges", joinColumns = @JoinColumn(name = "role_id"))
    private Set<Privilege> privileges = new HashSet<>();
    
    @Version
    private Long version;
    
    public Role(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Role name cannot be empty");
        }
        this.name = name.toUpperCase();
        this.privileges = new HashSet<>();
    }
    
    public void addPrivilege(Privilege privilege) {
        if (privilege == null) {
            throw new IllegalArgumentException("Privilege cannot be null");
        }
        this.privileges.add(privilege);
    }
    
    public void removePrivilege(Privilege privilege) {
        this.privileges.remove(privilege);
    }
    
    public Set<Privilege> getPrivileges() {
        return Set.copyOf(privileges);
    }
    
    public boolean hasPrivilege(String privilegeName) {
        return privileges.stream()
            .anyMatch(p -> p.getName().equals(privilegeName.toUpperCase()));
    }
}
