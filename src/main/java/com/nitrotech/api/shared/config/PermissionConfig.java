package com.nitrotech.api.shared.config;

import com.nitrotech.api.domain.permission.repository.PermissionRepository;
import com.nitrotech.api.domain.permission.usecase.ListPermissionGroupsUseCase;
import com.nitrotech.api.domain.permission.usecase.ListPermissionsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PermissionConfig {

    @Bean
    public ListPermissionsUseCase listPermissionsUseCase(PermissionRepository permissionRepository) {
        return new ListPermissionsUseCase(permissionRepository);
    }

    @Bean
    public ListPermissionGroupsUseCase listPermissionGroupsUseCase(PermissionRepository permissionRepository) {
        return new ListPermissionGroupsUseCase(permissionRepository);
    }
}
