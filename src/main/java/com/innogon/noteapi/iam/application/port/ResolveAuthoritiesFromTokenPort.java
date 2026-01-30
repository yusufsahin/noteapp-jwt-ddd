package com.innogon.noteapi.iam.application.port;

import org.springframework.security.core.GrantedAuthority;

import java.util.List;

/**
 * Port - Resolve Authorities from Token
 * Infrastructure will parse structured JWT and flatten to GrantedAuthority list
 */
public interface ResolveAuthoritiesFromTokenPort {
    
    /**
     * Extract authorities from JWT token
     * Parses structured authorities: [{role, privileges[]}]
     * Flattens to list: [ROLE_ADMIN, ROLE_MEMBER, READ_PRIVILEGE, ...]
     * Deduplicates privileges that appear in multiple roles
     * 
     * @param token JWT token string
     * @return Deduplicated list of GrantedAuthority (roles + privileges)
     */
    List<GrantedAuthority> extractAuthorities(String token);
}
