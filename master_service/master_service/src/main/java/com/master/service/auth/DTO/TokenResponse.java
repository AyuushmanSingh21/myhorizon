package com.master.service.auth.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponse {
    private String tokenType;
    private String accessToken;
    private String refreshToken;
    private int expiresIn;
}
