package com.master.service.mdm.model.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDimRequest {

    @NotNull(message = "Role ID is required")
    private Integer roleId;

    @NotNull(message = "Center ID is required")
    private Integer centerId;

    @NotBlank(message = "First name is required")
    @Pattern(
            regexp = "^[a-zA-Z\\- ]+$",
            message = "First name must contain only letters, hyphens and spaces"
    )
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last name is required")
    @Pattern(
            regexp = "^[a-zA-Z\\- ]+$",
            message = "Last name must contain only letters, hyphens and spaces"
    )
    private String lastName;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String emailId;

    private String password;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must be 10 digits"
    )
    private String phoneNumber;

    private String employerCurrentDesignation;
    private String employerHiringRole;

    @NotBlank(message = "isActive flag is required")
    @Pattern(
            regexp = "^[YN]$",
            message = "Active status must be either 'Y' or 'N'"
    )
    private String isActive;
}