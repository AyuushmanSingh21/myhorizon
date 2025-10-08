package com.master.service.mdm.controller;

import com.master.service.mdm.model.request.UserRoleDimRequest;
import com.master.service.mdm.model.response.UserRoleDimResponse;
import com.master.service.mdm.service.UserRoleDimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/mdm")
@RequiredArgsConstructor
public class UserRoleDimController {

    private final UserRoleDimService userRoleDimService;

    @GetMapping("/user-roles")
    public ResponseEntity<List<UserRoleDimResponse>> getAllUserRoles() {
        return ResponseEntity.ok(userRoleDimService.getAllUserRoles());
    }

    @GetMapping("/user-role/{id}")
    public ResponseEntity<UserRoleDimResponse> getUserRoleById(@PathVariable Integer id) {
        return ResponseEntity.ok(userRoleDimService.getUserRoleById(id));
    }

    @PostMapping("/user-role")
    public ResponseEntity<UserRoleDimResponse> saveUserRole(@Valid @RequestBody UserRoleDimRequest request) {
        UserRoleDimResponse saved = userRoleDimService.saveUserRole(request);
        return ResponseEntity.created(URI.create("/api/mdm/user-role/" + saved.getRoleId()))
                .body(saved);
    }

    @PutMapping("/user-role/{id}")
    public ResponseEntity<UserRoleDimResponse> updateUserRole(
            @PathVariable Integer id,
            @Valid @RequestBody UserRoleDimRequest request) {
        return ResponseEntity.ok(userRoleDimService.updateUserRole(id, request));
    }
}