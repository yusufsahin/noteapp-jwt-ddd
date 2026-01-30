package com.innogon.noteapi.iam.infrastructure.event;

import com.innogon.noteapi.iam.domain.model.UserLoggedInEvent;
import com.innogon.noteapi.iam.domain.model.UserPasswordChangedEvent;
import com.innogon.noteapi.iam.domain.model.UserRegisteredEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

/**
 * Domain Event Listener - Handles IAM domain events
 */
@Component
@Slf4j
public class IamEventListener {
    
    @ApplicationModuleListener
    public void on(UserRegisteredEvent event) {
        log.info("User registered: {} ({})", event.username(), event.email());
        // Additional logic: send welcome email, create default settings, etc.
    }
    
    @ApplicationModuleListener
    public void on(UserLoggedInEvent event) {
        log.info("User logged in: {}", event.username());
        // Additional logic: update last login time, log audit trail, etc.
    }
    
    @ApplicationModuleListener
    public void on(UserPasswordChangedEvent event) {
        log.info("User password changed: {}", event.userId());
        // Additional logic: send notification email, invalidate sessions, etc.
    }
}
