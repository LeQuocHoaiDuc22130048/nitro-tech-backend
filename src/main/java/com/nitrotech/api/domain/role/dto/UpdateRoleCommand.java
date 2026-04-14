package com.nitrotech.api.domain.role.dto;

public record UpdateRoleCommand(
        Long id,
        String name,
        String description,
        Boolean active
) {}
