package com.innogon.noteapi.iam.infrastructure.config;

import com.innogon.noteapi.iam.domain.model.Privilege;
import com.innogon.noteapi.iam.domain.model.Role;
import com.innogon.noteapi.iam.domain.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds default roles and privileges on first run.
 * Runs after Hibernate has created/updated the schema.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class IamDataSeeder implements ApplicationRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(ApplicationArguments args) {
        seedRoleMember();
        seedRoleAdmin();
    }

    private void seedRoleMember() {
        if (roleRepository.findByName("ROLE_MEMBER").isPresent()) {
            return;
        }
        Role role = new Role("ROLE_MEMBER");
        role.addPrivilege(new Privilege("READ_PRIVILEGE"));
        roleRepository.save(role);
        log.info("Seeded ROLE_MEMBER with READ_PRIVILEGE");
    }

    private void seedRoleAdmin() {
        if (roleRepository.findByName("ROLE_ADMIN").isPresent()) {
            return;
        }
        Role role = new Role("ROLE_ADMIN");
        role.addPrivilege(new Privilege("READ_PRIVILEGE"));
        role.addPrivilege(new Privilege("DELETE_PRIVILEGE"));
        roleRepository.save(role);
        log.info("Seeded ROLE_ADMIN with READ_PRIVILEGE, DELETE_PRIVILEGE");
    }
}
