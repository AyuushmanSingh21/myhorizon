package com.accenture.myhorizon.jobsmangement.dto;

import com.accenture.myhorizon.jobsmangement.entity.OrganizationEntity;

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
public class EmployerScreeningDTO {
	

	private int employerScreeningId;
	
	private int userId;

	private OrganizationDTO organizationDTO;


}
