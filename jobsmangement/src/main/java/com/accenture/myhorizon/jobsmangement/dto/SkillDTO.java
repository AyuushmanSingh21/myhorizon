package com.accenture.myhorizon.jobsmangement.dto;

import jakarta.persistence.Column;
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
public class SkillDTO {
	
	
	private int skillId;

	private String skillType;

	private String skillCode;

	private String skillName;

}
