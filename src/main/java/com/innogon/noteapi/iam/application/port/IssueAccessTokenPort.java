package com.innogon.noteapi.iam.application.port;

import java.util.Map;
import java.util.Set;

/**
 * Port - Issue Access Token
 * Infrastructure will implement JWT generation with structured authorities
 */
public interface IssueAccessTokenPort {
    
    /**
     * Generate access token with role-privilege structure
     * JWT claim format: {sub, authorities: [{role, privileges[]}]}
     * 
     * @param username Subject (username)
     * @param rolePrivileges Map of role name to set of privilege names
     * @return JWT access token string
     */
    String generateAccessToken(String username, Map<String, Set<String>> rolePrivileges);
}
