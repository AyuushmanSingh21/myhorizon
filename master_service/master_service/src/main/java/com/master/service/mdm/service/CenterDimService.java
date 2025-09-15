package com.master.service.mdm.service;

import com.master.service.mdm.mapper.CenterDimMapper;
import com.master.service.mdm.model.entity.CenterDimEntity;
import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.repository.CenterDimRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CenterDimService {

    private final CenterDimRepository centerDimRepository;
    private final CenterDimMapper centerDimMapper;

    public List<CenterDimResponse> getAllCenters() {
        return centerDimRepository.findAll()
                .stream()
                .map(centerDimMapper::toResponse)
                .toList();
    }

    @Transactional
    public CenterDimResponse saveCenter(CenterDimRequest request) {
        centerDimRepository.findByCenterNameAndZipCodeAndCityName(
                request.getCenterName(), request.getZipCode(), request.getCityName()
        ).ifPresent(existing -> {
            throw new IllegalArgumentException(
                    "Center already exists with same name, zip code, and city"
            );
        });

        String nextCode = generateNextCenterCode();

        CenterDimEntity entity = centerDimMapper.toEntity(request);
        entity.setCenterCode(nextCode);
        entity.setCreatedDate(LocalDateTime.now());
        entity.setUpdatedDate(LocalDateTime.now());

        CenterDimEntity saved = centerDimRepository.save(entity);

        return centerDimMapper.toResponse(saved);
    }

    private String generateNextCenterCode() {
        return centerDimRepository.findTopByOrderByCenterIdDesc()
                .map(last -> {
                    String lastCode = last.getCenterCode();
                    try {
                        int number = Integer.parseInt(lastCode.substring(1));
                        return String.format("C%04d", number + 1);
                    } catch (NumberFormatException ex) {
                        return "C0001";
                    }
                })
                .orElse("C0001");
    }

    @Transactional
    public CenterDimResponse updateCenterName(Integer centerId, String newCenterName) {
        CenterDimEntity entity = centerDimRepository.findById(centerId)
                .orElseThrow(() -> new IllegalArgumentException("Center not found with ID: " + centerId));

        entity.setCenterName(newCenterName);
        entity.setUpdatedDate(LocalDateTime.now());

        CenterDimEntity updated = centerDimRepository.save(entity);

        return centerDimMapper.toResponse(updated);
    }

    public CenterDimResponse getCenterById(Integer centerId) {
        CenterDimEntity entity = centerDimRepository.findById(centerId)
                .orElseThrow(() -> new IllegalArgumentException("Center not found with ID: " + centerId));

        return centerDimMapper.toResponse(entity);
    }
}