package com.accenture.myhorizon.jobsmangement.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import com.accenture.myhorizon.jobsmangement.dto.EmployerScreeningDTO;
import com.accenture.myhorizon.jobsmangement.dto.InterviewDTO;
import com.accenture.myhorizon.jobsmangement.dto.JobDetailsDTO;
import com.accenture.myhorizon.jobsmangement.dto.JobSkillMappingDTO;
import com.accenture.myhorizon.jobsmangement.dto.JobStudentMappingDTO;
import com.accenture.myhorizon.jobsmangement.dto.OrganizationDTO;
import com.accenture.myhorizon.jobsmangement.dto.SkillDTO;
import com.accenture.myhorizon.jobsmangement.entity.EmployerScreeningEntity;
import com.accenture.myhorizon.jobsmangement.entity.InterviewEntity;
import com.accenture.myhorizon.jobsmangement.entity.JobDetailsEntity;
import com.accenture.myhorizon.jobsmangement.entity.JobSkillMappingEntity;
import com.accenture.myhorizon.jobsmangement.entity.JobStudentMappingEntity;
import com.accenture.myhorizon.jobsmangement.entity.OrganizationEntity;
import com.accenture.myhorizon.jobsmangement.entity.SkillEntity;


@Mapper(componentModel = "spring")
public interface GetCommonModelMapper {
	
	//GetCommonModelMapper INSTANCE = Mappers.getMapper(GetCommonModelMapper.class);
	
	JobDetailsDTO jobDetailsEntityToDTO(JobDetailsEntity jobDetailsEntity);
	
	JobDetailsEntity jobDetailsDTOToEntity(JobDetailsDTO jobDetailsDTO);
	
	EmployerScreeningDTO employerScreeningEntityToDTO(EmployerScreeningEntity employerScreeningEntity);
	
	EmployerScreeningEntity employerScreeningDTOToEntity(EmployerScreeningDTO employerScreeningDTO);
	
	JobSkillMappingDTO jobSkillMappingEntityToDTO(JobSkillMappingEntity jobSkillMappingEntity);
	
	JobSkillMappingEntity jobSkillMappingEntity(JobSkillMappingDTO jobSkillMappingDTO);
	
	OrganizationDTO organizationEntityToDTO(OrganizationEntity organizationEntity);
	
	OrganizationEntity organizationDTOToEntity(OrganizationDTO organizationDTO);
	
	SkillDTO skillEntityToDTO(SkillEntity skillEntity);
	
	SkillEntity skillDTOToEntity(SkillDTO skillDTO);
	
	InterviewDTO interviewEntityToDTO(InterviewEntity interviewEntity);
	
	InterviewEntity interviewEntity(InterviewDTO interviewDTO);
	
	JobStudentMappingDTO jobStudentMappingEntityTODTO(JobStudentMappingEntity jobStudentMappingEntity);
	
	JobStudentMappingEntity jobStudentMappingDTOToEntity(JobStudentMappingDTO jobStudentMappingDTO);

}
