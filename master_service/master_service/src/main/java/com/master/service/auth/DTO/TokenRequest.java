package com.master.service.auth.DTO;

import lombok.Data;

@Data
public class TokenRequest {
    private String username;
    private String password;
}