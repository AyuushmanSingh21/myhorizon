package com.master.service.mdm.service;

import com.master.service.mdm.mapper.OrganizationDimMapper;
import com.master.service.mdm.model.entity.OrganizationDimEntity;
import com.master.service.mdm.model.request.OrganizationDimRequest;
import com.master.service.mdm.model.response.OrganizationDimResponse;
import com.master.service.mdm.repository.OrganizationDimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationDimService {

    private final OrganizationDimRepository organizationDimRepository;
    private final OrganizationDimMapper organizationDimMapper;

    public List<OrganizationDimResponse> getAllOrganizations() {
        return organizationDimRepository.findAll()
                .stream()
                .map(organizationDimMapper::toResponse)
                .toList();
    }

    public OrganizationDimResponse getOrganizationById(Integer id) {
        OrganizationDimEntity entity = organizationDimRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Organization not found with ID: " + id));
        return organizationDimMapper.toResponse(entity);
    }

    public OrganizationDimResponse saveOrganization(OrganizationDimRequest request) {
        organizationDimRepository.findByOrganizationName(request.getOrganizationName())
                .ifPresent(o -> { throw new IllegalArgumentException("Organization already exists"); });

        OrganizationDimEntity entity = organizationDimMapper.toEntity(request);
        OrganizationDimEntity saved = organizationDimRepository.save(entity);
        return organizationDimMapper.toResponse(saved);
    }

    public OrganizationDimResponse updateOrganization(Integer id, OrganizationDimRequest request) {
        OrganizationDimEntity entity = organizationDimRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Organization not found with ID: " + id));

        entity.setOrganizationName(request.getOrganizationName());
        OrganizationDimEntity updated = organizationDimRepository.save(entity);
        return organizationDimMapper.toResponse(updated);
    }
}