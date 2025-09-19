package com.master.service.mdm.repository;

import com.master.service.mdm.model.entity.UserDimEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserDimRepository extends JpaRepository<UserDimEntity, Integer> {
    Optional<UserDimEntity> findByEmailId(String emailId);
}