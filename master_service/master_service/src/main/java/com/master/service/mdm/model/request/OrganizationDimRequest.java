package com.master.service.mdm.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizationDimRequest {

    @NotBlank(message = "Organization name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "Organization name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String organizationName;
}