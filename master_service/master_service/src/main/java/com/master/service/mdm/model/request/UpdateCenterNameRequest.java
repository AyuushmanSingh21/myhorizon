package com.master.service.mdm.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UpdateCenterNameRequest {

    @NotBlank(message = "Center name cannot be blank")
    @Pattern(regexp = "^[a-zA-Z0-9\\-/&(), ]+$", message = "Invalid center name format")
    private String centerName;
}