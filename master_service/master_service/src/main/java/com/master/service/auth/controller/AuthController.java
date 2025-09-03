package com.master.service.auth.controller;

import com.master.service.auth.DTO.TokenResponse;
import com.master.service.auth.service.AuthService;
import com.master.service.auth.Exception.OAuth2Exception;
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

    @PostMapping("/token")
    public ResponseEntity<?> getToken(@RequestBody Map<String, String> params) {
        try {
            TokenResponse tokenResponse = authService.authenticateAndGenerateToken(params);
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
}
