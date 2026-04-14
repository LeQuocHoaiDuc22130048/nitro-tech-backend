package com.nitrotech.api.domain.permission.usecase;

import com.nitrotech.api.domain.permission.dto.PermissionGroupData;
import com.nitrotech.api.domain.permission.repository.PermissionRepository;

import java.util.List;

public class ListPermissionGroupsUseCase {

    private final PermissionRepository permissionRepository;

    public ListPermissionGroupsUseCase(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    public List<PermissionGroupData> execute() {
        return permissionRepository.findAllGrouped();
    }
}
