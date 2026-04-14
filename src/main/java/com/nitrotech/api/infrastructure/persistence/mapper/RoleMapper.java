package com.nitrotech.api.infrastructure.persistence.mapper;

import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.infrastructure.persistence.entity.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleData toData(RoleEntity entity);
}
