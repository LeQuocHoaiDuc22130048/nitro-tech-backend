package com.nitrotech.api.application.role.request;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AssignPermissionsRequest(
        @NotNull List<Long> permissionIds
) {}
