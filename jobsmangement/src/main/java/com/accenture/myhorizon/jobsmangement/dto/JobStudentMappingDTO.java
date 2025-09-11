package com.accenture.myhorizon.jobsmangement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
public class JobStudentMappingDTO {
	
	private int jobStudentMappingId;
	
	private JobDetailsDTO jobDetailsDTO;
	
	private int studentId;
	
	//add other columns

}
