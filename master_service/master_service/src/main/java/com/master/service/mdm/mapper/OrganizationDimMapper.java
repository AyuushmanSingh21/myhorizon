package com.master.service.mdm.mapper;


import com.master.service.mdm.model.entity.OrganizationDimEntity;
import com.master.service.mdm.model.request.OrganizationDimRequest;
import com.master.service.mdm.model.response.OrganizationDimResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrganizationDimMapper {
    OrganizationDimResponse toResponse(OrganizationDimEntity entity);

    @Mapping(target = "organizationId", ignore = true)
    OrganizationDimEntity toEntity(OrganizationDimRequest request);
}