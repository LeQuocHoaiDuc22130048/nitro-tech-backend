package com.nitrotech.api.domain.permission.repository;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.domain.permission.dto.PermissionGroupData;

import java.util.List;
import java.util.Optional;

public interface PermissionRepository {
    List<PermissionData> findAll();
    List<PermissionGroupData> findAllGrouped();
    Optional<PermissionData> findById(Long id);
    boolean existsAllByIds(List<Long> ids);
}
