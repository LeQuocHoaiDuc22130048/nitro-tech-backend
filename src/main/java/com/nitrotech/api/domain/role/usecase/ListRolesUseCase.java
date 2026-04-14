package com.nitrotech.api.domain.role.usecase;

import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.repository.RoleRepository;

import java.util.List;

public class ListRolesUseCase {

    private final RoleRepository roleRepository;

    public ListRolesUseCase(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<RoleData> execute() {
        return roleRepository.findAll();
    }
}
