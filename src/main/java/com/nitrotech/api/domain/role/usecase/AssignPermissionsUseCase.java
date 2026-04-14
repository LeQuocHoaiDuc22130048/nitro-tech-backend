package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.permission.exception.PermissionNotFoundException;
import com.nitrotech.api.domain.permission.repository.PermissionRepository;
import com.nitrotech.api.domain.role.dto.AssignPermissionsCommand;
import com.nitrotech.api.domain.role.exception.RoleNotFoundException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class AssignPermissionsUseCase {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public AssignPermissionsUseCase(RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public void execute(AssignPermissionsCommand command) {
        roleRepository.findById(command.roleId())
                .orElseThrow(() -> new RoleNotFoundException(command.roleId()));

        if (!command.permissionIds().isEmpty() && !permissionRepository.existsAllByIds(command.permissionIds())) {
            throw new PermissionNotFoundException(0L);
        }

        roleRepository.assignPermissions(command);
    }
}
