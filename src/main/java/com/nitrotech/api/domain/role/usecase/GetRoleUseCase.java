package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.exception.RoleNotFoundException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class GetRoleUseCase {

    private final RoleRepository roleRepository;

    public GetRoleUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleData execute(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException(id));
    }
}
