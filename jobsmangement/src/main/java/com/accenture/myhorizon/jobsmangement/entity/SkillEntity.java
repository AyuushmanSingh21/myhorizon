package com.accenture.myhorizon.jobsmangement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "skill_details")
public class SkillEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "skill_id")
	private int skillId;
	
	@Column(name = "skill_type")
	private String skillType;
	
	@Column(name = "skill_code")
	private String skillCode;
	
	@Column(name = "skill_name")
	private String skillName;
	
	@Column(name= "delete_flag")
	private String deleteFlag;
	
	@ManyToOne
	@JoinColumn(name = "job_skill_mapping_id")
	private JobSkillMappingEntity jobSkillMapping;

}
