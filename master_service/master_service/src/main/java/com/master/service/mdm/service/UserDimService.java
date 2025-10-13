package com.master.service.mdm.service;

import com.master.service.mdm.mapper.UserDimMapper;
import com.master.service.mdm.model.entity.UserDimEntity;
import com.master.service.mdm.model.response.UserDimResponse;
import com.master.service.mdm.repository.UserDimRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDimService {

    private final UserDimRepository userDimRepository;
    private final UserDimMapper userDimMapper;

    public List<UserDimResponse> getAllUsers() {
        return userDimRepository.findAll()
                .stream()
                .map(userDimMapper::toResponse)
                .toList();
    }

    public UserDimResponse getUserById(Integer userId) {
        UserDimEntity entity = userDimRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with ID: " + userId));

        return userDimMapper.toResponse(entity);
    }
}