package com.accenture.myhorizon.jobsmangement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.accenture.myhorizon.jobsmangement.entity.InterviewEntity;

@Repository
public interface InterviewRepository extends JpaRepository<InterviewEntity, Integer>{

	@Query("from InterviewEntity where deleteFlag = 'N' order by updatedDate")
	List<InterviewEntity> getAllInterview();

	@Query("from InterviewEntity where deleteFlag = 'N' and interviewId = ?1 ")
	InterviewEntity getInterviewById(int interviewId);

}
