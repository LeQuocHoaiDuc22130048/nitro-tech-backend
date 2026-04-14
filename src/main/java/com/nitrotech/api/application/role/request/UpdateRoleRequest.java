package com.nitrotech.api.application.role.request;

import jakarta.validation.constraints.Size;

public record UpdateRoleRequest(
        @Size(max = 100) String name,
        @Size(max = 500) String description,
        Boolean active
) {}
