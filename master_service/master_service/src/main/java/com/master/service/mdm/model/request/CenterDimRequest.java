package com.master.service.mdm.model.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CenterDimRequest {

    @NotBlank(message = "Center name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "Center name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String centerName;

    @NotNull(message = "City ID is required")
    private Integer cityId;

    @NotBlank(message = "City name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "City name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String cityName;

    @NotBlank(message = "State name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "State name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String stateName;

    @NotBlank(message = "Country name is required")
    @Pattern(
            regexp = "^[a-zA-Z0-9\\-/&(), ]+$",
            message = "Country name must be alphanumeric and can only contain -/&(), and spaces"
    )
    private String countryName;

    @NotNull(message = "Zip code is required")
    private Integer zipCode;

    private String createdBy;

    private String updatedBy;
}
