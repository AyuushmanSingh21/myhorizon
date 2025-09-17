package com.master.service.mdm.mapper;

import com.master.service.mdm.model.entity.UserRoleDimEntity;
import com.master.service.mdm.model.request.UserRoleDimRequest;
import com.master.service.mdm.model.response.UserRoleDimResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserRoleDimMapper {
    UserRoleDimResponse toResponse(UserRoleDimEntity entity);

    @Mapping(target = "roleId", ignore = true)
    UserRoleDimEntity toEntity(UserRoleDimRequest request);
}