package com.accenture.myhorizon.jobsmangement.service;

import org.springframework.http.ResponseEntity;

import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;

public interface JobDetailsService {

	ResponseEntity<Object> getAllJobs();

	ResponseEntity<Object> saveJob(JobDetailsDTO jobDetailsDTO);

	ResponseEntity<Object> getJobById(int jobId);

}
