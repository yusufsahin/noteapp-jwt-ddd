package com.innogon.noteapi.iam.infrastructure.security.adapter;

import com.innogon.noteapi.common.infrastructure.persistence.SecurityAuditorAware;
import com.innogon.noteapi.iam.domain.model.Privilege;
import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Adapter - Domain User to Spring Security UserDetails
 * Flattens roles and privileges to GrantedAuthority list (deduplicated)
 */
public class UserDetailsAdapter implements UserDetails, SecurityAuditorAware.HasUserId {
    
    private final User user;
    
    public UserDetailsAdapter(User user) {
        this.user = user;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();
        
        // Add roles
        for (Role role : user.getRoles()) {
            authorities.add(new SimpleGrantedAuthority(role.getName()));
            
            // Add privileges from each role
            for (Privilege privilege : role.getPrivileges()) {
                authorities.add(new SimpleGrantedAuthority(privilege.getName()));
            }
        }
        
        // Automatic deduplication by Set
        return authorities;
    }
    
    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }
    
    @Override
    public String getUsername() {
        return user.getUsername();
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return user.isAccountNonExpired();
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return user.isAccountNonLocked();
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return user.isCredentialsNonExpired();
    }
    
    @Override
    public boolean isEnabled() {
        return user.isEnabled();
    }
    
    public User getUser() {
        return user;
    }

    @Override
    public java.util.UUID getUserId() {
        return user.getId().value();
    }
}
