package com.accenture.myhorizon.jobsmangement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.accenture.myhorizon.jobsmangement.entity.JobDetailsEntity;

@Repository
public interface JobDetailsRepository extends JpaRepository<JobDetailsEntity, Integer> {

	@Query("from JobDetailsEntity where deleteFlag = 'N' order by updatedDate ")
	List<JobDetailsEntity> getAllJobs();

	@Query("from JobDetailsEntity where deleteFlag = 'N' and jobId = ?1 ")
	JobDetailsEntity getJobById(int jobId);

}
