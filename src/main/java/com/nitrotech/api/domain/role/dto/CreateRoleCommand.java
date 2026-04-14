package com.nitrotech.api.domain.role.dto;

public record CreateRoleCommand(
        String name,
        String slug,
        String description
) {}
