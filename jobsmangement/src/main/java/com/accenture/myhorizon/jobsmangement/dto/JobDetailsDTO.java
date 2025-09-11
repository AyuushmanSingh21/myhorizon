package com.accenture.myhorizon.jobsmangement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
public class JobDetailsDTO {
	

	private int jobId;

	private String jobTitle;

	private String jobType;

	private String skillType;

	//private String mandatorySkill;
	
	private List<Integer> skillIds;
	
	private String goodToHaveSkill;

	private String companyName;

	private String jobPostVisibility;

	private String jobDescription;

	private String doesThisJobRequiresRelevantJobExperience;

	private String jobExperienceRequired;
	
	private String doesThisJobRequiresAnySpecificEducationBackground;

	private String educationalRequirement;
	
	private String doesThisJobrequireAnyRelevantDocuments;

	private String documentsRequired;
	
	private int numberOfOpenings;
	
	private String jobLocation;

	private String salary;
	
	private LocalDate expiryDate;
	
	private EmployerScreeningDTO employerScreeningDTO;
	
	private OrganizationDTO organizationDTO;
	
	private char deleteFlag;
	
	private LocalDateTime createdDate;
	
	private int createdBy;
	
	private LocalDateTime updatedDate;
	
	private int updatedBy;

}
