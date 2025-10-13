package com.master.service.auth.service;

import com.master.service.auth.dto.TokenRequest;
import com.master.service.auth.dto.TokenResponse;
import com.master.service.auth.exception.OAuth2Exception;
import com.master.service.auth.config.OAuthClientProperties;
import com.master.service.auth.config.JwtTokenProperties;
import com.master.service.mdm.model.entity.UserDimEntity;
import com.master.service.mdm.repository.UserDimRepository;
import io.jsonwebtoken.*;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserDimRepository userRepository;
    private final TokenService tokenService;
    private final OAuthClientProperties clientProps;
    private final JwtTokenProperties jwtProps;

    public AuthService(UserDimRepository userRepository,
                       TokenService tokenService,
                       OAuthClientProperties clientProps,
                       JwtTokenProperties jwtProps) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
        this.clientProps = clientProps;
        this.jwtProps = jwtProps;
    }

    public TokenResponse authenticateAndGenerateToken(TokenRequest request) {
        String grantType = request.getGrantType();
        String clientId = request.getClientId();
        String clientSecretValue = request.getClientSecretValue();

        if (!clientProps.getClientId().equals(clientId) ||
                !clientProps.getClientSecret().equals(clientSecretValue)) {
            throw new OAuth2Exception("invalid_client", "Invalid client credentials");
        }

        if ("password".equalsIgnoreCase(grantType)) {
            return handlePasswordGrant(request);
        } else if ("refresh_token".equalsIgnoreCase(grantType)) {
            return handleRefreshGrant(request);
        } else {
            throw new OAuth2Exception("unsupported_grant_type", "Unsupported grant_type: " + grantType);
        }
    }

    private TokenResponse handlePasswordGrant(TokenRequest request) {
        String username = request.getLoginId();
        String password = request.getCredential();

        if (username == null || password == null) {
            throw new OAuth2Exception("invalid_request", "Missing username or password");
        }

        UserDimEntity user = userRepository.findActiveUserByEmail(username)
                .orElseThrow(() -> new OAuth2Exception("invalid_grant", "User not found or inactive"));

        if (!password.equals(user.getPassword())) {
            throw new OAuth2Exception("invalid_grant", "Invalid credentials");
        }

        String accessToken = tokenService.generateAccessToken(username);
        String refreshToken = tokenService.generateRefreshToken(username);

        return new TokenResponse("bearer", accessToken, refreshToken,
                (int) jwtProps.getAccessSeconds());
    }

    private TokenResponse handleRefreshGrant(TokenRequest request) {
        String refreshToken = request.getRefreshToken();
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

            return new TokenResponse("bearer", newAccessToken, newRefreshToken,
                    (int) jwtProps.getAccessSeconds());
        } catch (ExpiredJwtException e) {
            throw new OAuth2Exception("invalid_grant", "Refresh token expired");
        } catch (JwtException e) {
            throw new OAuth2Exception("invalid_grant", "Invalid refresh token");
        }
    }
}