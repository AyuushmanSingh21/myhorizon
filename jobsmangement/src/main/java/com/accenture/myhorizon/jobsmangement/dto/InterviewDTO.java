package com.accenture.myhorizon.jobsmangement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.accenture.myhorizon.jobsmangement.entity.JobStudentMappingEntity;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class InterviewDTO {
	
	private int interviewId;
	
	private JobStudentMappingDTO jobStudentMappingDTO;
	
	private String interviewName;
	
	private LocalDate interviewStartDate;
	
	private String interviewStartTime;
	
	private LocalDate interviewEndDate;
	
	private String interviewEndTime;
	
	private String address;
	
	private String zip;
	
	private String city;
	
	private String state;
	
	private String interviewMode;
	
	private String interviewLink;
	
	private String interviewAttended;
	
	private String selectionDoneBy;
	
	private String candidateSelected;
	
    private char deleteFlag;
    
	private LocalDateTime createdDate;
	
	private int createdBy;
	
	private LocalDateTime updatedDate;
	
	private int updatedBy;

}
