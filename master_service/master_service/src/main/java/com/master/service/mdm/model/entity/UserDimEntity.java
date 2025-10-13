package com.master.service.mdm.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "user_details_dim")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDimEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private UserRoleDimEntity role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "center_id", nullable = false)
    private CenterDimEntity center;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "email_id", nullable = false, unique = true)
    private String emailId;

    @Column(name = "password")
    private String authValue;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "employer_current_designation")
    private String employerCurrentDesignation;

    @Column(name = "employer_hiring_role")
    private String employerHiringRole;

    @Column(name = "is_active")
    private String isActive; // "Y" or "N"

    @Column(name = "created_date")
    private LocalDate createdDate;

    @Column(name = "updated_date")
    private LocalDate updatedDate;

    @Column(name = "created_by", length = 5, insertable = false)
    private String createdBy;

    @Column(name = "updated_by", length = 5, insertable = false)
    private String updatedBy;
}