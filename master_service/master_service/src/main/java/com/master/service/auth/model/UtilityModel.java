package com.master.service.auth.model;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import java.time.ZonedDateTime;

/**
 * The Class UtilityModel holds the dates for creation and updation.
 */
@MappedSuperclass

/**
 * Instantiates a new utility model.
 */
@Data

/**
 * Gets the creationDt/updatedDt
 *
 * @return creationDt/updatedDt
 */
@Getter

/**
 * Sets the new creationDt/updatedDt
 *
 * @param creationDt/updatedDt
 */
@Setter
@EntityListeners(AuditingEntityListener.class)
public abstract class UtilityModel{
	
	/** The creation date. */
	@Column(name = "created_date", nullable = false)
	@CreatedDate
	private ZonedDateTime creationDt;

	/** The updated date. */
	@Column(name = "updated_date", nullable = true)
	@LastModifiedDate
	private ZonedDateTime updatedDt;
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "created_by")
//	@Column(name = "created_by", nullable = false, length = 11)
//	private Integer userCreatedBy;
//
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "updated_by")
//	@Column(name = "updated_by", nullable = false, length = 11)
//	private Integer userUpdatedBy;
}
