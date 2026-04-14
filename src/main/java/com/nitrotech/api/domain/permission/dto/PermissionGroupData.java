package com.nitrotech.api.domain.permission.dto;

import java.util.List;

public record PermissionGroupData(
        String groupName,
        List<PermissionData> permissions
) {}
