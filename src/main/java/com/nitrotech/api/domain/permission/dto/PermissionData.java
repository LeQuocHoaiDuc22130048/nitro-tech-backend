package com.nitrotech.api.domain.permission.dto;

public record PermissionData(
        Long id,
        String name,
        String slug,
        String groupName,
        String description
) {}
