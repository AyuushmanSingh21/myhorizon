package com.accenture.myhorizon.jobsmangement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.myhorizon.jobsmangement.constant.URLConstants;
import com.accenture.myhorizon.jobsmangement.dto.InterviewDTO;
import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;
import com.accenture.myhorizon.jobsmangement.service.InterviewService;
import com.accenture.myhorizon.jobsmangement.service.JobDetailsService;

@RestController
@RequestMapping(value = URLConstants.INTERVIEW_URL)
public class InterviewController {
	
	
//	@Autowired
//	private InterviewService service;
//	
//	@GetMapping(URLConstants.GET_ALL_INTERVIEW)
//	public ResponseEntity<Object> getAllInterviews() {
//		return service.getAllInterviews();
//	}
//	
//	@PostMapping(URLConstants.SAVE_INTERVIEW)
//	public ResponseEntity<Object> saveInterview(@RequestBody List<InterviewDTO> interviewDTO) {
//		return service.saveInterview(interviewDTO);
//	}
//	
//	@GetMapping(URLConstants.GET_INTERVIEW_BY_ID)
//	public ResponseEntity<Object> getInterviewById(@RequestParam int interviewId) {
//		return service.getInterviewById(interviewId);
//	}

}
