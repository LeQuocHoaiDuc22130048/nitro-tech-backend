package com.nitrotech.api.shared.config;

import com.nitrotech.api.domain.permission.repository.PermissionRepository;
import com.nitrotech.api.domain.role.repository.RoleRepository;
import com.nitrotech.api.domain.role.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoleConfig {

    @Bean
    public CreateRoleUseCase createRoleUseCase(RoleRepository roleRepository) {
        return new CreateRoleUseCase(roleRepository);
    }

    @Bean
    public UpdateRoleUseCase updateRoleUseCase(RoleRepository roleRepository) {
        return new UpdateRoleUseCase(roleRepository);
    }

    @Bean
    public DeleteRoleUseCase deleteRoleUseCase(RoleRepository roleRepository) {
        return new DeleteRoleUseCase(roleRepository);
    }

    @Bean
    public GetRoleUseCase getRoleUseCase(RoleRepository roleRepository) {
        return new GetRoleUseCase(roleRepository);
    }

    @Bean
    public GetRoleWithPermissionsUseCase getRoleWithPermissionsUseCase(RoleRepository roleRepository) {
        return new GetRoleWithPermissionsUseCase(roleRepository);
    }

    @Bean
    public ListRolesUseCase listRolesUseCase(RoleRepository roleRepository) {
        return new ListRolesUseCase(roleRepository);
    }

    @Bean
    public AssignPermissionsUseCase assignPermissionsUseCase(RoleRepository roleRepository,
                                                             PermissionRepository permissionRepository) {
        return new AssignPermissionsUseCase(roleRepository, permissionRepository);
    }
}
