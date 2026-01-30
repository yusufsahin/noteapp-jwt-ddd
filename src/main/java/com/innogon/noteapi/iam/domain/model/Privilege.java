package com.innogon.noteapi.iam.domain.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

/**
 * Value Object - Privilege
 * Represents a specific permission/authority
 */
@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Privilege {
    
    @Column(nullable = false, length = 100)
    private String name;
    
    public Privilege(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Privilege name cannot be empty");
        }
        this.name = name.toUpperCase();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Privilege privilege = (Privilege) o;
        return Objects.equals(name, privilege.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    
    @Override
    public String toString() {
        return name;
    }
}
