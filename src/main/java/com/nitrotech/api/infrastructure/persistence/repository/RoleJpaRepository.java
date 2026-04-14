package com.nitrotech.api.infrastructure.persistence.repository;

import com.nitrotech.api.infrastructure.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {
    boolean existsBySlug(String slug);
    Optional<RoleEntity> findByIdAndDeletedAtIsNull(Long id);
    List<RoleEntity> findAllByDeletedAtIsNull();

    @Query("SELECT r FROM RoleEntity r LEFT JOIN FETCH r.permissions WHERE r.id = :id AND r.deletedAt IS NULL")
    Optional<RoleEntity> findByIdWithPermissions(@Param("id") Long id);
}
