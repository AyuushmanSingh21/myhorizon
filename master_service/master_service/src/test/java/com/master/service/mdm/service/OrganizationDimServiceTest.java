package com.master.service.mdm.service;

import com.master.service.mdm.mapper.OrganizationDimMapper;
import com.master.service.mdm.model.entity.OrganizationDimEntity;
import com.master.service.mdm.model.request.OrganizationDimRequest;
import com.master.service.mdm.model.response.OrganizationDimResponse;
import com.master.service.mdm.repository.OrganizationDimRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrganizationDimServiceTest {

    private OrganizationDimRepository repository;
    private OrganizationDimMapper mapper;
    private OrganizationDimService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(OrganizationDimRepository.class);
        mapper = Mockito.mock(OrganizationDimMapper.class);
        service = new OrganizationDimService(repository, mapper);
    }

    @Test
    void getAllOrganizations_shouldReturnList() {
        OrganizationDimEntity entity = new OrganizationDimEntity();
        entity.setOrganizationId(1);
        entity.setOrganizationName("Org A");

        OrganizationDimResponse response = new OrganizationDimResponse();
        response.setOrganizationId(1);
        response.setOrganizationName("Org A");

        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toResponse(entity)).thenReturn(response);

        List<OrganizationDimResponse> result = service.getAllOrganizations();
        assertEquals(1, result.size());
        assertEquals("Org A", result.getFirst().getOrganizationName());
    }

    @Test
    void getOrganizationById_shouldReturnOrganization() {
        OrganizationDimEntity entity = new OrganizationDimEntity();
        entity.setOrganizationId(1);
        entity.setOrganizationName("Org A");

        OrganizationDimResponse response = new OrganizationDimResponse();
        response.setOrganizationId(1);
        response.setOrganizationName("Org A");

        when(repository.findById(1)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(response);

        OrganizationDimResponse result = service.getOrganizationById(1);
        assertEquals("Org A", result.getOrganizationName());
    }

    @Test
    void getOrganizationById_shouldThrowForInvalidId() {
        when(repository.findById(999)).thenReturn(Optional.empty());
        Exception ex = assertThrows(IllegalArgumentException.class, () -> service.getOrganizationById(999));
        assertTrue(ex.getMessage().contains("Organization not found"));
    }

    @Test
    void saveOrganization_shouldReturnSavedOrganization() {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org X");

        OrganizationDimEntity entity = new OrganizationDimEntity();
        entity.setOrganizationId(101);
        entity.setOrganizationName("Org X");

        OrganizationDimResponse response = new OrganizationDimResponse();
        response.setOrganizationId(101);
        response.setOrganizationName("Org X");

        when(repository.findByOrganizationName("Org X")).thenReturn(Optional.empty());
        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toResponse(entity)).thenReturn(response);

        OrganizationDimResponse result = service.saveOrganization(request);
        assertEquals("Org X", result.getOrganizationName());
        assertEquals(101, result.getOrganizationId());
    }

    @Test
    void saveOrganization_shouldThrowForDuplicateName() {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org A");

        OrganizationDimEntity existing = new OrganizationDimEntity();
        existing.setOrganizationId(1);
        existing.setOrganizationName("Org A");

        when(repository.findByOrganizationName("Org A")).thenReturn(Optional.of(existing));

        Exception ex = assertThrows(IllegalArgumentException.class, () -> service.saveOrganization(request));
        assertEquals("Organization already exists", ex.getMessage());
    }

    @Test
    void updateOrganization_shouldReturnUpdatedOrganization() {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org Updated");

        OrganizationDimEntity entity = new OrganizationDimEntity();
        entity.setOrganizationId(1);
        entity.setOrganizationName("Org A");

        OrganizationDimResponse response = new OrganizationDimResponse();
        response.setOrganizationId(1);
        response.setOrganizationName("Org Updated");

        when(repository.findById(1)).thenReturn(Optional.of(entity));
        when(repository.save(entity)).thenReturn(entity);
        when(mapper.toResponse(entity)).thenReturn(response);

        OrganizationDimResponse result = service.updateOrganization(1, request);
        assertEquals("Org Updated", result.getOrganizationName());
    }

    @Test
    void updateOrganization_shouldThrowForInvalidId() {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org Updated");

        when(repository.findById(999)).thenReturn(Optional.empty());
        Exception ex = assertThrows(IllegalArgumentException.class, () -> service.updateOrganization(999, request));
        assertTrue(ex.getMessage().contains("Organization not found"));
    }
}