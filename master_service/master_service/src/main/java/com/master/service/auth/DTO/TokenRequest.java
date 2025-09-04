package com.master.service.auth.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenRequest {

    @NotBlank
    @JsonProperty("grant_type")
    private String grantType;

    @NotBlank
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_secret")
    private String clientSecretValue;

    @JsonProperty("username")
    private String userName;

    @JsonProperty("password")
    private String userPassword;

    @JsonProperty("refresh_token")
    private String refreshToken;
}