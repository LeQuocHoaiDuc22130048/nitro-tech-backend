package com.nitrotech.api.infrastructure.persistence.repository;

import com.nitrotech.api.infrastructure.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PermissionJpaRepository extends JpaRepository<PermissionEntity, Long> {
    List<PermissionEntity> findAllByDeletedAtIsNull();
    long countByIdInAndDeletedAtIsNull(List<Long> ids);
}
