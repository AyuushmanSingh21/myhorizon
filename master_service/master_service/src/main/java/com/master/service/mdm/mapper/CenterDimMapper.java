package com.master.service.mdm.mapper;

import com.master.service.mdm.model.entity.CenterDimEntity;
import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CenterDimMapper {
    CenterDimResponse toResponse(CenterDimEntity entity);

    @Mapping(target = "centerId", ignore = true)
    CenterDimEntity toEntity(CenterDimRequest request);
}