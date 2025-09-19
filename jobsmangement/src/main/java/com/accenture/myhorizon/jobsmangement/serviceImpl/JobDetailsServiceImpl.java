package com.accenture.myhorizon.jobsmangement.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.accenture.myhorizon.jobsmangement.constant.MyHorizonErrorStatus;
import com.accenture.myhorizon.jobsmangement.dto.EmployerScreeningDTO;
import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;
import com.accenture.myhorizon.jobsmangement.dto.OrganizationDTO;
import com.accenture.myhorizon.jobsmangement.entity.EmployerScreeningEntity;
import com.accenture.myhorizon.jobsmangement.entity.JobDetailsEntity;
import com.accenture.myhorizon.jobsmangement.entity.JobSkillMappingEntity;
import com.accenture.myhorizon.jobsmangement.entity.OrganizationEntity;
import com.accenture.myhorizon.jobsmangement.entity.SkillEntity;
import com.accenture.myhorizon.jobsmangement.mapper.GetCommonModelMapper;
import com.accenture.myhorizon.jobsmangement.repository.JobDetailsRepository;
import com.accenture.myhorizon.jobsmangement.repository.OrganizationRepository;
import com.accenture.myhorizon.jobsmangement.repository.SkillRepository;
import com.accenture.myhorizon.jobsmangement.service.JobDetailsService;
import com.accenture.myhorizon.jobsmangement.util.ResponseBody;

@Service
public class JobDetailsServiceImpl implements JobDetailsService {
	
	@Autowired
	private JobDetailsRepository repository;
	
	@Autowired
	private SkillRepository skillRepository;
	
	@Autowired
	private OrganizationRepository organizationRepository;
	
//	@Autowired
//	private GetCommonModelMapper mapper;

	@Override
	public ResponseEntity<Object> getAllJobs() {
		
		ResponseBody response = new ResponseBody();
		
		List<JobDetailsEntity> allJobs = repository.getAllJobs();
		
		if(!allJobs.isEmpty()) {
			List<JobDetailsDTO> jobsDTO = allJobs.stream().map(job->mapJobDetailsEntityToDTO(job)
			).collect(Collectors.toList());
			
			
			if(!jobsDTO.isEmpty()) {	
				response.setResponseObject(jobsDTO);
				response.setResponseStatus("Data fetched successfully");
				response.setResponseStatusCode(MyHorizonErrorStatus.Success.getErrorCode());
				return new ResponseEntity<>(response, HttpStatus.OK);
			}
		
		}
		response.setResponseObject(null);
		response.setResponseStatus("No Data found");
		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
		return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
	}


	@Override
	public ResponseEntity<Object> saveJob(JobDetailsDTO jobDetailsDTO) {
		ResponseBody response = new ResponseBody();
		
		JobSkillMappingEntity jobSkillMappingEntity = new JobSkillMappingEntity();
		
		if(!jobDetailsDTO.getSkillIds().isEmpty()) {
			
			List<SkillEntity> skillByIds = skillRepository.getSkillByIds(jobDetailsDTO.getSkillIds());
			jobSkillMappingEntity.setSkillEntity(skillByIds);
			
		}
		
		JobDetailsEntity jobDetailEntity = mapJobDetailsDTOToEntity(jobDetailsDTO);
		
		if(jobDetailsDTO.getJobId()!=0) {
			jobDetailEntity.setDeleteFlag('N');
			jobDetailEntity.setCreatedDate(LocalDateTime.now());
		}	
		jobDetailEntity.setUpdatedDate(LocalDateTime.now());
		
		if(jobDetailEntity.getCreatedBy()!=0) {
			OrganizationEntity organizationEntityByUserId = organizationRepository.getOrganizationEntityByUserId(jobDetailEntity.getCreatedBy());
			
			jobDetailEntity.setOrganizationEntity(organizationEntityByUserId);
		}
		
		jobDetailEntity.addJobSkillMapping(jobSkillMappingEntity);
		
		JobDetailsEntity save = repository.save(jobDetailEntity);
		
		if(save != null) {
			response.setResponseObject(null);
			response.setResponseStatus("Data saved successfully");
			response.setResponseStatusCode(MyHorizonErrorStatus.Success.getErrorCode());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		
		response.setResponseObject(null);
		response.setResponseStatus("Data not saved");
		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@Override
	public ResponseEntity<Object> getJobById(int jobId) {
		
		ResponseBody response = new ResponseBody();
		
		JobDetailsEntity jobById = repository.getJobById(jobId);
		
		if(jobById!=null) {
			response.setResponseObject(jobById);
			response.setResponseStatus("Data saved successfully");
			response.setResponseStatusCode(MyHorizonErrorStatus.Success.getErrorCode());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
		
		response.setResponseObject(null);
		response.setResponseStatus("No Data found");
		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
		return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
	}
	
	public JobDetailsDTO mapJobDetailsEntityToDTO(JobDetailsEntity entity) {
	    if (entity == null) {
	        return null;
	    }

	    JobDetailsDTO dto = new JobDetailsDTO();

	    dto.setJobId(entity.getJobId());
	    dto.setJobTitle(entity.getJobTitle());
	    dto.setJobType(entity.getJobType());
	    dto.setSkillType(entity.getSkillType());
	    // Assuming you have a method to extract skill IDs from entity skills
//	    dto.setSkillIds(entity.getSkillEntities().stream()
//	                       .map(SkillEntity::getId) // or appropriate getter
//	                       .collect(Collectors.toList()));
	    dto.setGoodToHaveSkill(entity.getGoodToHaveSkill());
	    dto.setCompanyName(entity.getCompanyName());
	    dto.setJobPostVisibility(entity.getJobPostVisibility());
	    dto.setJobDescription(entity.getJobDescription());
	    dto.setDoesThisJobRequiresRelevantJobExperience(entity.getDoesThisJobRequiresRelevantJobExperience());
	    dto.setJobExperienceRequired(entity.getJobExperienceRequired());
	    dto.setDoesThisJobRequiresAnySpecificEducationBackground(entity.getDoesThisJobRequiresAnySpecificEducationBackground());
	    dto.setEducationalRequirement(entity.getEducationalRequirement());
	    dto.setDoesThisJobrequireAnyRelevantDocuments(entity.getDoesThisJobrequireAnyRelevantDocuments());
	    dto.setDocumentsRequired(entity.getDocumentsRequired());
	    dto.setNumberOfOpenings(entity.getNumberOfOpenings());
	    dto.setJobLocation(entity.getJobLocation());
	    dto.setSalary(entity.getSalary());
	    dto.setExpiryDate(entity.getExpiryDate());

	    // If EmployerScreeningDTO and OrganizationDTO are mapped similarly:
	    dto.setEmployerScreeningDTO(mapEmployerScreeningEntityToDTO(entity.getEmployerScreeningEntity()));
	    dto.setOrganizationDTO(mapOrganizationEntityToDTO(entity.getOrganizationEntity()));

	    dto.setDeleteFlag(entity.getDeleteFlag());
	    dto.setCreatedDate(entity.getCreatedDate());
	    dto.setCreatedBy(entity.getCreatedBy());
	    dto.setUpdatedDate(entity.getUpdatedDate());
	    dto.setUpdatedBy(entity.getUpdatedBy());

	    return dto;
	}
	
	public OrganizationDTO mapOrganizationEntityToDTO(OrganizationEntity entity) {
	    if (entity == null) {
	        return null;
	    }
	    OrganizationDTO dto = new OrganizationDTO();
	    dto.setOrganizationId(entity.getOrganizationId());
	    dto.setOrganizationName(entity.getOrganizationName());
	    return dto;
	}

	public EmployerScreeningDTO mapEmployerScreeningEntityToDTO(EmployerScreeningEntity entity) {
	    if (entity == null) {
	        return null;
	    }
	    EmployerScreeningDTO dto = new EmployerScreeningDTO();
	    dto.setEmployerScreeningId(entity.getEmployerScreeningId());
	    dto.setUserId(entity.getUserId());
	    dto.setOrganizationDTO(mapOrganizationEntityToDTO(entity.getOrganizationEntity()));
	    return dto;
	}
	
	public JobDetailsEntity mapJobDetailsDTOToEntity(JobDetailsDTO dto) {
	    if (dto == null) {
	        return null;
	    }

	    JobDetailsEntity entity = new JobDetailsEntity();

	    entity.setJobId(dto.getJobId());
	    entity.setJobTitle(dto.getJobTitle());
	    entity.setJobType(dto.getJobType());
	    entity.setSkillType(dto.getSkillType());

	    // Assuming you'll handle mapping skill IDs back to SkillEntity elsewhere
	    // entity.setSkillEntities(fetchSkillEntitiesByIds(dto.getSkillIds()));

	    entity.setGoodToHaveSkill(dto.getGoodToHaveSkill());
	    entity.setCompanyName(dto.getCompanyName());
	    entity.setJobPostVisibility(dto.getJobPostVisibility());
	    entity.setJobDescription(dto.getJobDescription());
	    entity.setDoesThisJobRequiresRelevantJobExperience(dto.getDoesThisJobRequiresRelevantJobExperience());
	    entity.setJobExperienceRequired(dto.getJobExperienceRequired());
	    entity.setDoesThisJobRequiresAnySpecificEducationBackground(dto.getDoesThisJobRequiresAnySpecificEducationBackground());
	    entity.setEducationalRequirement(dto.getEducationalRequirement());
	    entity.setDoesThisJobrequireAnyRelevantDocuments(dto.getDoesThisJobrequireAnyRelevantDocuments());
	    entity.setDocumentsRequired(dto.getDocumentsRequired());
	    entity.setNumberOfOpenings(dto.getNumberOfOpenings());
	    entity.setJobLocation(dto.getJobLocation());
	    entity.setSalary(dto.getSalary());
	    entity.setExpiryDate(dto.getExpiryDate());

	    entity.setEmployerScreeningEntity(mapEmployerScreeningDTOToEntity(dto.getEmployerScreeningDTO()));
	    entity.setOrganizationEntity(mapOrganizationDTOToEntity(dto.getOrganizationDTO()));

	    entity.setDeleteFlag(dto.getDeleteFlag());
	    entity.setCreatedDate(dto.getCreatedDate());
	    entity.setCreatedBy(dto.getCreatedBy());
	    entity.setUpdatedDate(dto.getUpdatedDate());
	    entity.setUpdatedBy(dto.getUpdatedBy());

	    return entity;
	}
	
	public OrganizationEntity mapOrganizationDTOToEntity(OrganizationDTO dto) {
	    if (dto == null) {
	        return null;
	    }

	    OrganizationEntity entity = new OrganizationEntity();
	    entity.setOrganizationId(dto.getOrganizationId());
	    entity.setOrganizationName(dto.getOrganizationName());
	    return entity;
	}
	public EmployerScreeningEntity mapEmployerScreeningDTOToEntity(EmployerScreeningDTO dto) {
	    if (dto == null) {
	        return null;
	    }

	    EmployerScreeningEntity entity = new EmployerScreeningEntity();
	    entity.setEmployerScreeningId(dto.getEmployerScreeningId());
	    entity.setUserId(dto.getUserId());
	    entity.setOrganizationEntity(mapOrganizationDTOToEntity(dto.getOrganizationDTO()));
	    return entity;
	}

}
