package com.master.service.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "app_user_dim")
@JsonIgnoreProperties(value = { "createdDt", "updatedDt" }, allowGetters = true)
public class AppUserEntity extends UtilityModel {

	@Id
	@Column(name = "user_id", nullable = false, length = 11)
	private int userId;

	@Column(name = "user_type", nullable = false, length = 11)
	private String userType;

	@Column(name = "first_name", nullable = false, length = 45)
	private String firstName;

	@Column(name = "middle_name", nullable = false, length = 15)
	private String middleName;

	@Column(name = "last_name", nullable = false, length = 25)
	private String lastName;

	@Column(name = "date_of_birth", nullable = false, length = 25)
	private LocalDate dateOfBirth;

	@Column(name = "email_id", nullable = false, length = 25)
	private String emailId;

	@Column(name = "password", nullable = true, length = 45)
	private String authValue;

	@Column(name = "contact_no", nullable = true, length = 10)
	private String contactNo;

	@Column(name = "Center", nullable = false, length = 11)
	private String center;

	@Column(name = "user_status", nullable = false, length = 1)
	private char userStatus;
}
