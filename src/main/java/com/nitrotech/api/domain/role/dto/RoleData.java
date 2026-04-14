package com.nitrotech.api.domain.role.dto;

public record RoleData(
        Long id,
        String name,
        String slug,
        String description,
        boolean active
) {}
