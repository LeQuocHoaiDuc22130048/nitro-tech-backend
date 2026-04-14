package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.dto.RoleWithPermissionsData;
import com.nitrotech.api.domain.role.exception.RoleNotFoundException;
import com.nitrotech.api.domain.role.repository.RoleRepository;

public class GetRoleWithPermissionsUseCase {

    private final RoleRepository roleRepository;

    public GetRoleWithPermissionsUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleWithPermissionsData execute(Long id) {
        return roleRepository.findByIdWithPermissions(id)
                .orElseThrow(() -> new RoleNotFoundException(id));
    }
}
