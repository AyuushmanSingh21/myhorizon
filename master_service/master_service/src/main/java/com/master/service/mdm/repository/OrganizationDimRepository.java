package com.master.service.mdm.repository;

import com.master.service.mdm.model.entity.OrganizationDimEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrganizationDimRepository extends JpaRepository<OrganizationDimEntity, Integer> {
    Optional<OrganizationDimEntity> findByOrganizationName(String organizationName);
}