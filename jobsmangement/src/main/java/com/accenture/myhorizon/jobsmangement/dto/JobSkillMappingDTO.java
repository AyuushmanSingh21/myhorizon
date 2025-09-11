package com.accenture.myhorizon.jobsmangement.dto;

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
public class JobSkillMappingDTO {
	
	private int jobSkillMappingId;
	
	private JobDetailsDTO jobDetailsDTO;

	private SkillDTO skillDTO;

}
