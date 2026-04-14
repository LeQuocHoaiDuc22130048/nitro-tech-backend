package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.dto.UpdateRoleCommand;
import com.nitrotech.api.domain.role.exception.RoleNotFoundException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class UpdateRoleUseCase {

    private final RoleRepository roleRepository;

    public UpdateRoleUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleData execute(UpdateRoleCommand command) {
        roleRepository.findById(command.id())
                .orElseThrow(() -> new RoleNotFoundException(command.id()));
        return roleRepository.update(command);
    }
}
