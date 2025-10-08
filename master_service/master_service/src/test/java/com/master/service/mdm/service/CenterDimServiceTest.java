package com.master.service.mdm.service;

import com.master.service.mdm.mapper.CenterDimMapper;
import com.master.service.mdm.model.entity.CenterDimEntity;
import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.repository.CenterDimRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CenterDimServiceTest {

    @Mock
    private CenterDimRepository centerDimRepository;

    @Mock
    private CenterDimMapper centerDimMapper;

    @InjectMocks
    private CenterDimService centerDimService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void test_getAllCenters_returnsMappedList() {
        CenterDimEntity entity = new CenterDimEntity();
        CenterDimResponse response = CenterDimResponse.builder().centerId(1).build();

        when(centerDimRepository.findAll()).thenReturn(List.of(entity));
        when(centerDimMapper.toResponse(entity)).thenReturn(response);

        List<CenterDimResponse> result = centerDimService.getAllCenters();

        assertEquals(1, result.size());
        assertEquals(response, result.getFirst());
        verify(centerDimRepository).findAll();
        verify(centerDimMapper).toResponse(entity);
    }

    @Test
    void test_saveCenter_savesNewCenter() {
        CenterDimRequest request = new CenterDimRequest();
        request.setCenterName("Test Center");
        request.setCityName("Test City");
        request.setZipCode(12345);

        CenterDimEntity entity = new CenterDimEntity();
        CenterDimEntity savedEntity = new CenterDimEntity();
        savedEntity.setCenterCode("C0001");

        CenterDimResponse response = CenterDimResponse.builder().centerCode("C0001").build();

        when(centerDimRepository.findByCenterNameAndZipCodeAndCityName(
                anyString(), anyInt(), anyString()
        )).thenReturn(Optional.empty());
        when(centerDimRepository.findTopByOrderByCenterIdDesc()).thenReturn(Optional.empty());
        when(centerDimMapper.toEntity(request)).thenReturn(entity);
        when(centerDimRepository.save(entity)).thenReturn(savedEntity);
        when(centerDimMapper.toResponse(savedEntity)).thenReturn(response);

        CenterDimResponse result = centerDimService.saveCenter(request);

        assertEquals("C0001", result.getCenterCode());
        verify(centerDimRepository).save(entity);
    }

    @Test
    void test_saveCenter_throwsExceptionIfDuplicate() {
        CenterDimRequest request = new CenterDimRequest();
        request.setCenterName("Test Center");
        request.setCityName("Test City");
        request.setZipCode(12345);

        CenterDimEntity existingEntity = new CenterDimEntity();
        CenterDimEntity entityFromMapper = new CenterDimEntity();

        when(centerDimRepository.findByCenterNameAndZipCodeAndCityName(
                anyString(), anyInt(), anyString()
        )).thenReturn(Optional.of(existingEntity));
        when(centerDimMapper.toEntity(any())).thenReturn(entityFromMapper);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> centerDimService.saveCenter(request));

        assertTrue(ex.getMessage().contains("Center already exists"));
    }

    @Test
    void test_saveCenter_generateNextCenterCodeIncrement() {
        CenterDimRequest request = new CenterDimRequest();
        request.setCenterName("Test Center");
        request.setCityName("Test City");
        request.setZipCode(12345);

        CenterDimEntity entity = new CenterDimEntity();
        CenterDimEntity savedEntity = new CenterDimEntity();
        savedEntity.setCenterCode("C0006");

        CenterDimResponse response = CenterDimResponse.builder().centerCode("C0006").build();

        CenterDimEntity lastEntity = new CenterDimEntity();
        lastEntity.setCenterCode("C0005");

        when(centerDimRepository.findByCenterNameAndZipCodeAndCityName(anyString(), anyInt(), anyString()))
                .thenReturn(Optional.empty());
        when(centerDimRepository.findTopByOrderByCenterIdDesc()).thenReturn(Optional.of(lastEntity));
        when(centerDimMapper.toEntity(request)).thenReturn(entity);
        when(centerDimRepository.save(entity)).thenReturn(savedEntity);
        when(centerDimMapper.toResponse(savedEntity)).thenReturn(response);

        CenterDimResponse result = centerDimService.saveCenter(request);

        assertEquals("C0006", result.getCenterCode());
    }

    @Test
    void test_updateCenterName_success() {
        CenterDimEntity entity = new CenterDimEntity();
        entity.setCenterId(1);
        entity.setCenterName("Old Name");

        CenterDimResponse response = CenterDimResponse.builder().centerName("New Name").build();

        when(centerDimRepository.findById(1)).thenReturn(Optional.of(entity));
        when(centerDimRepository.save(entity)).thenReturn(entity);
        when(centerDimMapper.toResponse(entity)).thenReturn(response);

        CenterDimResponse result = centerDimService.updateCenterName(1, "New Name");

        assertEquals("New Name", result.getCenterName());
        verify(centerDimRepository).save(entity);
    }

    @Test
    void test_updateCenterName_throwsExceptionIfNotFound() {
        when(centerDimRepository.findById(1)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> centerDimService.updateCenterName(1, "New Name"));

        assertTrue(ex.getMessage().contains("Center not found"));
    }

    @Test
    void test_getCenterById_success() {
        CenterDimEntity entity = new CenterDimEntity();
        CenterDimResponse response = CenterDimResponse.builder().centerId(1).build();

        when(centerDimRepository.findById(1)).thenReturn(Optional.of(entity));
        when(centerDimMapper.toResponse(entity)).thenReturn(response);

        CenterDimResponse result = centerDimService.getCenterById(1);

        assertEquals(1, result.getCenterId());
        verify(centerDimRepository).findById(1);
    }

    @Test
    void test_getCenterById_throwsExceptionIfNotFound() {
        when(centerDimRepository.findById(1)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> centerDimService.getCenterById(1));

        assertTrue(ex.getMessage().contains("Center not found"));
    }
}
