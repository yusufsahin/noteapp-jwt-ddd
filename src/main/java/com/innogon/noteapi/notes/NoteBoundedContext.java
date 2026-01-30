package com.innogon.noteapi.notes;

import org.springframework.modulith.ApplicationModule;

/**
 * Note Bounded Context - Spring Modulith Module
 * 
 * This package represents the Note bounded context following DDD principles:
 * - domain: Contains the core business logic (entities, value objects, domain events, repository interfaces)
 * - application: Contains use cases (commands, queries, handlers, DTOs)
 * - infrastructure: Contains technical implementation (JPA repositories, event listeners)
 * - presentation: Contains API layer (controllers, exception handlers)
 */
@ApplicationModule(
    displayName = "Note Context",
    allowedDependencies = {}
)
public class NoteBoundedContext {
}
