package com.accenture.myhorizon.jobsmangement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Table(name = "job_student_mapping")
public class JobStudentMappingEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "job_student_mapping_id")
	private int jobStudentMappingId;
	
	@ManyToOne
	@JoinColumn(name = "job_id")
	private JobDetailsEntity jobDetailsEntity;
	
	
	//need to map
	@Column(name = "student_id")
	private int studentId;
	
	//add all other columns


}
