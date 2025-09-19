package com.accenture.myhorizon.jobsmangement.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.accenture.myhorizon.jobsmangement.dto.InterviewDTO;

public interface InterviewService {

	ResponseEntity<Object> getAllInterviews();

	ResponseEntity<Object> saveInterview(List<InterviewDTO> interviewDTO);

	ResponseEntity<Object> getInterviewById(int interviewId);

}
