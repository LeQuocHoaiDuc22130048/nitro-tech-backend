package com.nitrotech.api.infrastructure.persistence.repository;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.domain.permission.dto.PermissionGroupData;
import com.nitrotech.api.domain.permission.repository.PermissionRepository;
import com.nitrotech.api.infrastructure.persistence.mapper.PermissionMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PermissionRepositoryImpl implements PermissionRepository {

    private final PermissionJpaRepository jpa;
    private final PermissionMapper mapper;

    public PermissionRepositoryImpl(PermissionJpaRepository jpa, PermissionMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public List<PermissionData> findAll() {
        return jpa.findAllByDeletedAtIsNull().stream().map(mapper::toData).toList();
    }

    @Override
    public List<PermissionGroupData> findAllGrouped() {
        Map<String, List<PermissionData>> grouped = jpa.findAllByDeletedAtIsNull().stream()
                .map(mapper::toData)
                .collect(Collectors.groupingBy(p -> p.groupName() != null ? p.groupName() : "other"));

        return grouped.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> new PermissionGroupData(e.getKey(), e.getValue()))
                .toList();
    }

    @Override
    public Optional<PermissionData> findById(Long id) {
        return jpa.findById(id)
                .filter(e -> e.getDeletedAt() == null)
                .map(mapper::toData);
    }

    @Override
    public boolean existsAllByIds(List<Long> ids) {
        return jpa.countByIdInAndDeletedAtIsNull(ids) == ids.size();
    }
}
