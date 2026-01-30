package com.innogon.noteapi.iam.domain.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Aggregate Root - User Entity
 * Represents a user with authentication and authorization details
 * Domain rule: User can exist without roles (zero or N roles)
 */
@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_username", columnList = "username", unique = true),
    @Index(name = "idx_email", columnList = "email", unique = true)
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends AbstractAggregateRoot<User> {
    
    @EmbeddedId
    private UserId id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String username;
    
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(nullable = false, length = 255)
    private String passwordHash;
    
    @Column(length = 50)
    private String firstname;
    
    @Column(length = 50)
    private String lastname;
    
    @Column(length = 20)
    private String phoneNumber;
    
    @Column(length = 500)
    private String picture;
    
    @Column(nullable = false)
    private boolean enabled = true;
    
    @Column(nullable = false)
    private boolean accountNonExpired = true;
    
    @Column(nullable = false)
    private boolean accountNonLocked = true;
    
    @Column(nullable = false)
    private boolean credentialsNonExpired = true;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @Version
    private Long version;
    
    private User(UserId id, String username, String email, String passwordHash,
                 String firstname, String lastname, String phoneNumber, String picture) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.firstname = firstname;
        this.lastname = lastname;
        this.phoneNumber = phoneNumber;
        this.picture = picture;
        this.roles = new HashSet<>();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        
        // Register domain event
        registerEvent(new UserRegisteredEvent(this.id, username, email));
    }
    
    /**
     * Factory method: Create new user (register)
     */
    public static User create(String username, String email, String passwordHash,
                              String firstname, String lastname, String phoneNumber, String picture) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash cannot be empty");
        }
        
        UserId userId = UserId.generate();
        return new User(userId, username, email, passwordHash, firstname, lastname, phoneNumber, picture);
    }
    
    /**
     * Domain rule: User can exist without roles (zero or N roles)
     */
    public void addRole(Role role) {
        if (role == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        this.roles.add(role);
        this.updatedAt = LocalDateTime.now();
    }
    
    public void removeRole(Role role) {
        this.roles.remove(role);
        this.updatedAt = LocalDateTime.now();
    }
    
    public Set<Role> getRoles() {
        return Set.copyOf(roles);
    }
    
    /**
     * Domain query: Get all privileges from all roles (deduplicated)
     */
    public Set<Privilege> getAllPrivileges() {
        return roles.stream()
            .flatMap(role -> role.getPrivileges().stream())
            .collect(Collectors.toSet());
    }
    
    /**
     * Domain query: Check if user has specific role
     */
    public boolean hasRole(String roleName) {
        return roles.stream()
            .anyMatch(role -> role.getName().equals(roleName.toUpperCase()));
    }
    
    /**
     * Domain query: Check if user has specific privilege
     */
    public boolean hasPrivilege(String privilegeName) {
        return roles.stream()
            .anyMatch(role -> role.hasPrivilege(privilegeName));
    }
    
    /**
     * Domain logic: Update profile
     */
    public void updateProfile(String firstname, String lastname, String phoneNumber, String picture) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.phoneNumber = phoneNumber;
        this.picture = picture;
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Domain logic: Change password
     */
    public void changePassword(String newPasswordHash) {
        if (newPasswordHash == null || newPasswordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash cannot be empty");
        }
        this.passwordHash = newPasswordHash;
        this.updatedAt = LocalDateTime.now();
        
        registerEvent(new UserPasswordChangedEvent(this.id));
    }
    
    /**
     * Domain logic: Lock/unlock account
     */
    public void lock() {
        this.accountNonLocked = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void unlock() {
        this.accountNonLocked = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Domain logic: Enable/disable account
     */
    public void enable() {
        this.enabled = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void disable() {
        this.enabled = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Publish domain event - delegates to AbstractAggregateRoot.registerEvent
     */
    public void publishDomainEvent(Object event) {
        registerEvent(event);
    }
}
