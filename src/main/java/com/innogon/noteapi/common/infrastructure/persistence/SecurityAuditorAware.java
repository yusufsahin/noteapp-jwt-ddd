package com.innogon.noteapi.common.infrastructure.persistence;

import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;
import java.util.UUID;

/**
 * AuditorAware implementation that extracts current user ID from SecurityContext.
 * Used by Spring Data JPA Auditing for @CreatedBy and @LastModifiedBy fields.
 */
public class SecurityAuditorAware implements AuditorAware<UUID> {

    @Override
    @NonNull
    public Optional<UUID> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal())) {
            return Optional.empty();
        }

        Object principal = authentication.getPrincipal();

        // Assuming principal is a UserDetails-like object with getId() or similar
        // Adjust based on your IAM UserDetails implementation
        if (principal instanceof HasUserId hasUserId) {
            return Optional.of(hasUserId.getUserId());
        }

        return Optional.empty();
    }

    /**
     * Marker interface for principals that provide a user ID.
     * Implement in your UserDetails or similar authentication principal.
     */
    public interface HasUserId {
        UUID getUserId();
    }
}
