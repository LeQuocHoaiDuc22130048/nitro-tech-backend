package com.nitrotech.api.infrastructure.persistence.mapper;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.infrastructure.persistence.entity.PermissionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    PermissionData toData(PermissionEntity entity);
}
