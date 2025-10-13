package com.master.service.mdm.controller;

import com.master.service.mdm.model.response.UserDimResponse;
import com.master.service.mdm.service.UserDimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mdm")
@RequiredArgsConstructor
public class UserDimController {

    private final UserDimService userDimService;

    @GetMapping("/users")
    public ResponseEntity<List<UserDimResponse>> getAllUsers() {
        return ResponseEntity.ok(userDimService.getAllUsers());
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDimResponse> getUserById(@PathVariable("id") Integer userId) {
        return ResponseEntity.ok(userDimService.getUserById(userId));
    }
}