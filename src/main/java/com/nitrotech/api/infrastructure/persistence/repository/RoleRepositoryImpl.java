package com.nitrotech.api.infrastructure.persistence.repository;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.domain.role.dto.AssignPermissionsCommand;
import com.nitrotech.api.domain.role.dto.CreateRoleCommand;
import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.dto.RoleWithPermissionsData;
import com.nitrotech.api.domain.role.dto.UpdateRoleCommand;
import com.nitrotech.api.domain.role.repository.RoleRepository;
import com.nitrotech.api.infrastructure.persistence.entity.PermissionEntity;
import com.nitrotech.api.infrastructure.persistence.entity.RoleEntity;
import com.nitrotech.api.infrastructure.persistence.mapper.PermissionMapper;
import com.nitrotech.api.infrastructure.persistence.mapper.RoleMapper;
import com.nitrotech.api.shared.exception.NotFoundException;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class RoleRepositoryImpl implements RoleRepository {

    private final RoleJpaRepository jpa;
    private final PermissionJpaRepository permissionJpa;
    private final RoleMapper mapper;
    private final PermissionMapper permissionMapper;

    public RoleRepositoryImpl(RoleJpaRepository jpa, PermissionJpaRepository permissionJpa,
                               RoleMapper mapper, PermissionMapper permissionMapper) {
        this.jpa = jpa;
        this.permissionJpa = permissionJpa;
        this.mapper = mapper;
        this.permissionMapper = permissionMapper;
    }

    @Override
    public RoleData create(CreateRoleCommand command) {
        RoleEntity entity = new RoleEntity();
        entity.setName(command.name());
        entity.setSlug(command.slug());
        entity.setDescription(command.description());
        return mapper.toData(jpa.save(entity));
    }

    @Override
    public RoleData update(UpdateRoleCommand command) {
        RoleEntity entity = jpa.findByIdAndDeletedAtIsNull(command.id())
                .orElseThrow(() -> new NotFoundException("ROLE_NOT_FOUND", "Role with ID " + command.id() + " not found"));
        if (command.name() != null) entity.setName(command.name());
        if (command.description() != null) entity.setDescription(command.description());
        if (command.active() != null) entity.setActive(command.active());
        entity.setUpdatedAt(LocalDateTime.now());
        return mapper.toData(jpa.save(entity));
    }

    @Override
    public void delete(Long id) {
        jpa.findByIdAndDeletedAtIsNull(id).ifPresent(entity -> {
            entity.setDeletedAt(LocalDateTime.now());
            jpa.save(entity);
        });
    }

    @Override
    public Optional<RoleData> findById(Long id) {
        return jpa.findByIdAndDeletedAtIsNull(id).map(mapper::toData);
    }

    @Override
    public Optional<RoleWithPermissionsData> findByIdWithPermissions(Long id) {
        return jpa.findByIdWithPermissions(id).map(entity -> {
            List<PermissionData> permissions = entity.getPermissions().stream()
                    .filter(p -> p.getDeletedAt() == null)
                    .map(permissionMapper::toData)
                    .toList();
            return new RoleWithPermissionsData(
                    entity.getId(), entity.getName(), entity.getSlug(),
                    entity.getDescription(), entity.isActive(), permissions
            );
        });
    }

    @Override
    public List<RoleData> findAll() {
        return jpa.findAllByDeletedAtIsNull().stream().map(mapper::toData).toList();
    }

    @Override
    public boolean existsBySlug(String slug) {
        return jpa.existsBySlug(slug);
    }

    @Override
    public void assignPermissions(AssignPermissionsCommand command) {
        RoleEntity role = jpa.findByIdWithPermissions(command.roleId())
                .orElseThrow(() -> new NotFoundException("ROLE_NOT_FOUND", "Role with ID " + command.roleId() + " not found"));

        Set<PermissionEntity> newPermissions = command.permissionIds().stream()
                .map(pid -> permissionJpa.findById(pid)
                        .orElseThrow(() -> new NotFoundException("PERMISSION_NOT_FOUND", "Permission " + pid + " not found")))
                .collect(Collectors.toSet());

        role.setPermissions(newPermissions);
        jpa.save(role);
    }
}
