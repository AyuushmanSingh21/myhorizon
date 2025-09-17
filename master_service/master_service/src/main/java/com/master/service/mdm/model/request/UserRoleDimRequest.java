package com.master.service.mdm.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRoleDimRequest {

    @NotBlank(message = "Role name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "Role name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String roleName;
}