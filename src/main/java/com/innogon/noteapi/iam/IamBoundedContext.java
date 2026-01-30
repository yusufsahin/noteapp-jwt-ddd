package com.innogon.noteapi.iam;

import org.springframework.modulith.ApplicationModule;

/**
 * IAM Bounded Context - Spring Modulith Module
 * 
 * This package represents the Identity and Access Management (IAM) bounded context following DDD principles:
 * - domain: Contains the core business logic (User aggregate, Role entity, Privilege value object, 
 *           RefreshToken entity, domain events, repository interfaces, domain exceptions)
 * - application: Contains use cases (commands, queries, handlers, DTOs, ports)
 * - infrastructure: Contains technical implementation (JWT provider, security filters, adapters,
 *                   JPA repositories, event listeners)
 * - presentation: Contains API layer (auth controller)
 * 
 * Features:
 * - JWT-based authentication with structured authorities (role-privilege mapping)
 * - Refresh token with strict rotation policy
 * - Password encoding (BCrypt)
 * - Default role assignment (ROLE_MEMBER) on registration
 * - Domain events (UserRegistered, UserLoggedIn, UserPasswordChanged)
 * - CQRS pattern (command/query handlers)
 * - Hexagonal architecture (ports and adapters)
 */
@ApplicationModule(
    displayName = "IAM Context",
    allowedDependencies = {}
)
public class IamBoundedContext {
}
