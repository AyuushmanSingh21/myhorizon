package com.accenture.myhorizon.jobsmangement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.myhorizon.jobsmangement.constant.URLConstants;
import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;
import com.accenture.myhorizon.jobsmangement.service.JobDetailsService;

@RestController
@RequestMapping(value = URLConstants.JOB_URL)
public class JobDetailsController {
	
	@Autowired
	private JobDetailsService service;
	
	@GetMapping(URLConstants.GET_ALL_JOB)
	public ResponseEntity<Object> getAllJobs() {
		return service.getAllJobs();
	}
	
	@PostMapping(URLConstants.SAVE_JOB)
	public ResponseEntity<Object> saveJob(@RequestBody JobDetailsDTO jobDetailsDTO) {
		return service.saveJob(jobDetailsDTO);
	}
	
	@GetMapping(URLConstants.GET_JOB_BY_ID)
	public ResponseEntity<Object> getJobById(@RequestParam int jobId) {
		return service.getJobById(jobId);
	}

}
