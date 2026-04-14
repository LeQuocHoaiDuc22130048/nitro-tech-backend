package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.dto.CreateRoleCommand;
import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.exception.RoleSlugAlreadyExistsException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class CreateRoleUseCase {

    private final RoleRepository roleRepository;

    public CreateRoleUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleData execute(CreateRoleCommand command) {
        if (roleRepository.existsBySlug(command.slug())) {
            throw new RoleSlugAlreadyExistsException(command.slug());
        }
        return roleRepository.create(command);
    }
}
