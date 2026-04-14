package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.exception.RoleNotFoundException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class DeleteRoleUseCase {

    private final RoleRepository roleRepository;

    public DeleteRoleUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void execute(Long id) {
        roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException(id));
        roleRepository.delete(id);
    }
}
