package com.master.service.mdm.mapper;

import com.master.service.mdm.model.entity.UserDimEntity;
import com.master.service.mdm.model.request.UserDimRequest;
import com.master.service.mdm.model.response.UserDimResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDimMapper {

    UserDimResponse toResponse(UserDimEntity entity);

    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "center", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    UserDimEntity toEntity(UserDimRequest request);
}