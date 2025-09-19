package com.master.service.mdm.model.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDimResponse {

    private Integer userId;
    private Integer roleId;
    private String roleName;
    private Integer centerId;
    private String centerName;

    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate dob;
    private String emailId;
    private String phoneNumber;
    private String employerCurrentDesignation;
    private String employerHiringRole;
    private String isActive;
}