package com.accenture.myhorizon.jobsmangement.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.accenture.myhorizon.jobsmangement.constant.MyHorizonErrorStatus;
import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;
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

	@Override
	public ResponseEntity<Object> getAllJobs() {
		
		ResponseBody response = new ResponseBody();
		
		List<JobDetailsEntity> allJobs = repository.getAllJobs();
		
		if(!allJobs.isEmpty()) {
			List<JobDetailsDTO> jobsDTO = allJobs.stream().map(job->GetCommonModelMapper.INSTANCE.jobDetailsEntityToDTO(job)).collect(Collectors.toList());
			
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
		
		JobDetailsEntity jobDetailEntity = GetCommonModelMapper.INSTANCE.jobDetailsDTOToEntity(jobDetailsDTO);
		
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

}
