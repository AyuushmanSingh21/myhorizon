package com.master.service.mdm.service;

import com.master.service.mdm.mapper.CenterDimMapper;
import com.master.service.mdm.model.entity.CenterDimEntity;
import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.repository.CenterDimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}