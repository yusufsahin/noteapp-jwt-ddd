package com.innogon.noteapi.config;

import com.innogon.noteapi.common.infrastructure.persistence.SecurityAuditorAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.UUID;

/**
 * JPA Configuration - AuditAware + JaVers
 */
@Configuration
@EnableJpaRepositories(basePackages = {
    "com.innogon.noteapi.notes.infrastructure.persistence",
    "com.innogon.noteapi.iam.infrastructure.persistence"
})
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@EnableTransactionManagement
public class JpaConfig {

    @Bean
    public AuditorAware<UUID> auditorProvider() {
        return new SecurityAuditorAware();
    }
}
