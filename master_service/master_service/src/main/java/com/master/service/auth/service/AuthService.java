package com.master.service.auth.service;

import com.master.service.auth.model.AppUserEntity;
import com.master.service.auth.repository.AppUserRepository;
import com.master.service.auth.DTO.TokenResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final TokenService tokenService;

    public AuthService(AppUserRepository userRepository, TokenService tokenService) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
    }

    public TokenResponse authenticateAndGenerateToken(Map<String, String> params) {
        String grantType = params.get("grant_type");
        String clientId = params.get("client_id");
        String clientSecret = params.get("client_secret");
        String username = params.get("username");
        String password = params.get("password");

        //  Validate required parameters
        if (grantType == null || clientId == null || clientSecret == null || username == null || password == null) {
            throw new IllegalArgumentException("Missing required parameters");
        }

        //  Check grant type
        if (!"password".equalsIgnoreCase(grantType)) {
            throw new IllegalArgumentException("Unsupported grant_type");
        }

        //  Validate client credentials (can be moved to config for better practice)
        if (!"app-client".equals(clientId) || !"app-secret".equals(clientSecret)) {
            throw new IllegalArgumentException("Invalid client credentials");
        }

        //  Find user
        AppUserEntity user = userRepository.getAppUserByEmail(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        //  Validate password
        if (!user.getPassword().equals(password)) {
            System.out.println("Password matched");
            throw new IllegalArgumentException("Invalid password");
        }

        //  Generate tokens
        String accessToken = tokenService.generateAccessToken(username);
        String refreshToken = tokenService.generateRefreshToken(username);

        return new TokenResponse("bearer", accessToken, refreshToken, 900);
    }
}
