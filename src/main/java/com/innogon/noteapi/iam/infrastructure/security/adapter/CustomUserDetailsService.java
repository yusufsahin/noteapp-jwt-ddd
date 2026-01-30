package com.innogon.noteapi.iam.infrastructure.security.adapter;

import com.innogon.noteapi.iam.application.port.LoadUserByUsernamePort;
import com.innogon.noteapi.iam.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Custom UserDetailsService implementation
 * Loads user from domain via port and adapts to Spring Security UserDetails
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    
    private final LoadUserByUsernamePort loadUserPort;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = loadUserPort.loadByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        
        return new UserDetailsAdapter(user);
    }
}
