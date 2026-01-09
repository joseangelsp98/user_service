package com.joseangel.user_service.config;

import com.joseangel.user_service.model.Role;
import com.joseangel.user_service.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {

    private final RoleRepository roleRepo;

    public DataInitializer(RoleRepository roleRepo) {
        this.roleRepo = roleRepo;
    }

    @PostConstruct
    public void initRoles() {
        createRoleIfNotExists("ROLE_USER");
        createRoleIfNotExists("ROLE_ADMIN");
    }

    private void createRoleIfNotExists(String name) {
        roleRepo.findByName(name).orElseGet(() -> {
            Role r = Role.builder().name(name).build();
            return roleRepo.save(r);
        });
    }
}