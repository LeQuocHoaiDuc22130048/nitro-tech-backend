package com.nitrotech.api.domain.role.dto;

import com.nitrotech.api.domain.permission.dto.PermissionData;

import java.util.List;

public record RoleWithPermissionsData(
        Long id,
        String name,
        String slug,
        String description,
        boolean active,
        List<PermissionData> permissions
) {}
