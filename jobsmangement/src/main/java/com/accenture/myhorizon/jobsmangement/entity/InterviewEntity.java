package com.accenture.myhorizon.jobsmangement.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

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
@Table(name = "interview_details")
public class InterviewEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "interview_id")
	private int interviewId;
	
	@ManyToOne
	@JoinColumn(name = "job_student_mapping_id")
	private JobStudentMappingEntity jobStudentMappingEntity;
	
	@Column(name = "interview_name", length = 45)
	private String interviewName;
	
	@Column(name = "interview_start_timestamp")
	private LocalDate interviewStartDate;
	
	@Column(name = "interview_start_time")
	private String interviewStartTime;
	
	@Column(name = "interview_end_timestamp")
	private LocalDate interviewEndDate;
	
	@Column(name = "interview_end_time")
	private String interviewEndTime;
	
	@Column(name = "address", length = 255)
	private String address;
	
	@Column(name = "zip")
	private String zip;
	
	@Column(name = "city", length = 45)
	private String city;
	
	@Column(name = "state", length = 45)
	private String state;
	
	@Column(name = "interview_mode", length = 20)
	private String interviewMode;
	
	@Column(name = "interview_link", length = 255)
	private String interviewLink;
	
	@Column(name = "interview_attended", length = 10)
	private String interviewAttended;
	
	@Column(name = "selection_done_by", length = 100)
	private String selectionDoneBy;
	
	@Column(name = "candidate_selected", length = 10)
	private String candidateSelected;
	
    @Column(name = "delete_flag", length = 1)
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
