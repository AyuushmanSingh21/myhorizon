package com.master.service.mdm.model.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizationDimResponse {
    private Integer organizationId;
    private String organizationName;
}