package com.nitrotech.api.domain.role.dto;

import java.util.List;

public record AssignPermissionsCommand(
        Long roleId,
        List<Long> permissionIds
) {}
