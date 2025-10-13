package com.master.service.mdm.model.response;

import com.master.service.mdm.model.entity.CenterDimEntity;
import com.master.service.mdm.model.entity.UserRoleDimEntity;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDimResponse {

    private Integer userId;
    private String firstName;
    private String middleName;
    private String lastName;
    private LocalDate dob;
    private String emailId;
    private String phoneNumber;
    private String employerCurrentDesignation;
    private String employerHiringRole;
    private String isActive;

    private CenterDimResponse center;
    private UserRoleDimEntity role;
}