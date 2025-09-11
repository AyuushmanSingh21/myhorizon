package com.accenture.myhorizon.jobsmangement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "job_details")
public class JobDetailsEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "job_id")
	private int jobId;

	@Column(name = "job_title")
	private String jobTitle;
	
	@Column(name = "job_type")
	private String jobType;
	
	@Column(name = "skill_type")
	private String skillType;
	
//	@Column(name = "mandatory_skill")
//	private String mandatorySkill;
	
//	@ManyToMany
//	@JoinColumn(name = "job_skill_mapping_id")
//	private List<JobSkillMappingEntity> jobSkillMappingEntity;
	
	@OneToMany(mappedBy = "jobDetailsEntity", cascade = CascadeType.ALL)
    private List<JobSkillMappingEntity> jobSkillMappings = new ArrayList<>();

    // Add helper method
    public void addJobSkillMapping(JobSkillMappingEntity mapping) {
        jobSkillMappings.add(mapping);
        mapping.setJobDetailsEntity(this);
    }
	
	@Column(name = "good_to_have_skill")
	private String goodToHaveSkill;
	
	@Column(name = "company_name")
	private String companyName;
	
	@Column(name = "job_post_visibility")
	private String jobPostVisibility;
	
	@Column(name = "job_description")
	private String jobDescription;
	
	@Column(name = "does_this_job_requires_relevant_job_experience")
	private String doesThisJobRequiresRelevantJobExperience;
	
	@Column(name = "job_experience_required")
	private String jobExperienceRequired;
	
	@Column(name = "does_this_job_requires_any_specific_education_background")
	private String doesThisJobRequiresAnySpecificEducationBackground;
	
	@Column(name = "educational_requirement")
	private String educationalRequirement;
	
	@Column(name = "does_this_job_require_any_relevant_documents")
	private String doesThisJobrequireAnyRelevantDocuments;
	
	@Column(name = "documents_required")
	private String documentsRequired;
	
	@Column(name = "number_of_openings")
	private int numberOfOpenings;
	
	@Column(name = "job_location")
	private String jobLocation;
	
	@Column(name = "salary")
	private String salary;
	
	@Column(name = "expiry_date")
	private LocalDate expiryDate;
	
	@ManyToOne
	@JoinColumn(name = "employer_screening_id")
	private EmployerScreeningEntity employerScreeningEntity;
	
	@ManyToOne
	@JoinColumn(name = "organization_id")
	private OrganizationEntity organizationEntity;
	
	@Column(name = "delete_flag")
	private char deleteFlag;
	
	@Column(name = "created_date")
	private LocalDateTime createdDate;
	
	@Column(name = "created_by")
	private int createdBy;
	
	@Column(name = "updated_date")
	private LocalDateTime updatedDate;
	
	@Column(name = "updated_by")
	private int updatedBy;

}
