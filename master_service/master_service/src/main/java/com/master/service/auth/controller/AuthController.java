package com.master.service.auth.controller;

import com.master.service.auth.dto.TokenRequest;
import com.master.service.auth.dto.TokenResponse;
import com.master.service.auth.exception.OAuth2Exception;
import com.master.service.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/oauth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/token", consumes = "application/json")
    public ResponseEntity<Object> getToken(@Valid @RequestBody TokenRequest request) {
        try {
            TokenResponse tokenResponse = authService.authenticateAndGenerateToken(request);
            return ResponseEntity.ok(tokenResponse);
        } catch (OAuth2Exception ex) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of(
                            "error", ex.getErrorCode(),
                            "error_description", ex.getDescription()
                    ));
        } catch (Exception ex) {
            return ResponseEntity
                    .internalServerError()
                    .body(Map.of(
                            "error", "server_error",
                            "error_description", "Internal server error"
                    ));
        }
    }

    @PostMapping(value = "/token", consumes = "application/x-www-form-urlencoded")
    public ResponseEntity<Object> getTokenFromForm(TokenRequest request) {
        return getToken(request);
    }
}