package com.master.service.mdm.service;

import com.master.service.mdm.mapper.UserRoleDimMapper;
import com.master.service.mdm.model.entity.UserRoleDimEntity;
import com.master.service.mdm.model.request.UserRoleDimRequest;
import com.master.service.mdm.model.response.UserRoleDimResponse;
import com.master.service.mdm.repository.UserRoleDimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserRoleDimService {

    private final UserRoleDimRepository userRoleDimRepository;
    private final UserRoleDimMapper userRoleDimMapper;

    public List<UserRoleDimResponse> getAllUserRoles() {
        return userRoleDimRepository.findAll()
                .stream()
                .map(userRoleDimMapper::toResponse)
                .toList();
    }

    public UserRoleDimResponse getUserRoleById(Integer id) {
        return userRoleDimRepository.findById(id)
                .map(userRoleDimMapper::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("User role not found with ID: " + id));
    }

    public UserRoleDimResponse saveUserRole(UserRoleDimRequest request){
        userRoleDimRepository.findByRoleName(request.getRoleName())
                .ifPresent(r -> { throw new IllegalArgumentException("User role already exists"); });

        UserRoleDimEntity entity = userRoleDimMapper.toEntity(request);
        UserRoleDimEntity saved = userRoleDimRepository.save(entity);
        return userRoleDimMapper.toResponse(saved);
    }

    public UserRoleDimResponse updateUserRole(Integer id, UserRoleDimRequest request) {
        UserRoleDimEntity entity = userRoleDimRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User role not found with ID: " + id));

        entity.setRoleName(request.getRoleName());
        UserRoleDimEntity updated = userRoleDimRepository.save(entity);
        return userRoleDimMapper.toResponse(updated);
    }
}
