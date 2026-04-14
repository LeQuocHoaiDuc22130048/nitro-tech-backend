package com.nitrotech.api.domain.role.repository;

import com.nitrotech.api.domain.role.dto.AssignPermissionsCommand;
import com.nitrotech.api.domain.role.dto.CreateRoleCommand;
import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.dto.RoleWithPermissionsData;
import com.nitrotech.api.domain.role.dto.UpdateRoleCommand;

import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    RoleData create(CreateRoleCommand command);
    RoleData update(UpdateRoleCommand command);
    void delete(Long id);
    Optional<RoleData> findById(Long id);
    Optional<RoleWithPermissionsData> findByIdWithPermissions(Long id);
    List<RoleData> findAll();
    boolean existsBySlug(String slug);
    void assignPermissions(AssignPermissionsCommand command);
}
