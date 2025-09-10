package com.master.service.mdm.repository;

import com.master.service.mdm.model.entity.CenterDimEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CenterDimRepository extends JpaRepository<CenterDimEntity, Integer> {

    Optional<CenterDimEntity> findByCenterNameAndZipCodeAndCityName(
            String centerName, Integer zipCode, String cityName
    );

    Optional<CenterDimEntity> findTopByOrderByCenterIdDesc();
}