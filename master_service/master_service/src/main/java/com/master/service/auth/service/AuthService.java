package com.master.service.auth.service;

import com.master.service.auth.model.AppUserEntity;
import com.master.service.auth.repository.AppUserRepository;
import com.master.service.auth.Exception.OAuth2Exception;
import com.master.service.auth.DTO.TokenResponse;
import io.jsonwebtoken.*;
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

        if (!"app-client".equals(clientId) || !"app-secret".equals(clientSecret)) {
            throw new OAuth2Exception("invalid_client", "Invalid client credentials");
        }

        if ("password".equalsIgnoreCase(grantType)) {
            return handlePasswordGrant(params);
        } else if ("refresh_token".equalsIgnoreCase(grantType)) {
            return handleRefreshGrant(params);
        } else {
            throw new OAuth2Exception("unsupported_grant_type", "Unsupported grant_type: " + grantType);
        }
    }

    private TokenResponse handlePasswordGrant(Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");

        if (username == null || password == null) {
            throw new OAuth2Exception("invalid_request", "Missing username or password");
        }

        AppUserEntity user = userRepository.getAppUserByEmail(username)
                .orElseThrow(() -> new OAuth2Exception("invalid_grant", "User not found"));

        if (!user.getPassword().equals(password)) {
            throw new OAuth2Exception("invalid_grant", "Invalid credentials");
        }

        String accessToken = tokenService.generateAccessToken(username);
        String refreshToken = tokenService.generateRefreshToken(username);

        return new TokenResponse("bearer", accessToken, refreshToken, TokenService.ACCESS_TOKEN_VALIDITY_SECONDS);
    }

    private TokenResponse handleRefreshGrant(Map<String, String> params) {
        String refreshToken = params.get("refresh_token");
        if (refreshToken == null) {
            throw new OAuth2Exception("invalid_request", "Missing refresh_token");
        }

        try {
            Jws<Claims> claims = tokenService.parseToken(refreshToken);
            String tokenType = claims.getBody().get("token_type", String.class);

            if (!"refresh".equals(tokenType)) {
                throw new OAuth2Exception("invalid_grant", "Provided token is not a refresh token");
            }

            String username = claims.getBody().getSubject();

            String newAccessToken = tokenService.generateAccessToken(username);
            String newRefreshToken = tokenService.generateRefreshToken(username);

            return new TokenResponse("bearer", newAccessToken, newRefreshToken, TokenService.ACCESS_TOKEN_VALIDITY_SECONDS);
        } catch (ExpiredJwtException e) {
            throw new OAuth2Exception("invalid_grant", "Refresh token expired");
        } catch (JwtException e) {
            throw new OAuth2Exception("invalid_grant", "Invalid refresh token");
        }
    }
}