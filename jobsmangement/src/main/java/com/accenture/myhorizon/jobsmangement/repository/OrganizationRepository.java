package com.accenture.myhorizon.jobsmangement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.accenture.myhorizon.jobsmangement.entity.JobDetailsEntity;
import com.accenture.myhorizon.jobsmangement.entity.OrganizationEntity;

@Repository
public interface OrganizationRepository extends JpaRepository<OrganizationEntity, Integer>{
	
	@Query(value="SELECT * FROM organization_details where organization_id IN (SELECT organization_id from user_details where user_id = ?1);",nativeQuery = true)
	OrganizationEntity getOrganizationEntityByUserId(int userId);

}
