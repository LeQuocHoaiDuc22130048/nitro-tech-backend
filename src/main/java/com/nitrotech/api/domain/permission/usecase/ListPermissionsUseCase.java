package com.nitrotech.api.domain.permission.usecase;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.domain.permission.repository.PermissionRepository;

import java.util.List;

public class ListPermissionsUseCase {

    private final PermissionRepository permissionRepository;

    public ListPermissionsUseCase(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    public List<PermissionData> execute() {
        return permissionRepository.findAll();
    }
}
