package com.accenture.myhorizon.jobsmangement.entity;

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
@Table(name = "job_skill_mapping")
public class JobSkillMappingEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "job_skill_mapping_id")
	private int jobSkillMappingId;
	
	
	@ManyToOne
	@JoinColumn(name = "job_id")
	private JobDetailsEntity jobDetailsEntity;
	
	@OneToMany(mappedBy = "jobSkillMapping", cascade = CascadeType.ALL)
	private List<SkillEntity> skillEntity;

}
