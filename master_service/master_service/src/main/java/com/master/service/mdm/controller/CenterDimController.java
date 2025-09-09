package com.master.service.mdm.controller;

import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.service.CenterDimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/mdm/centers")
@RequiredArgsConstructor
public class CenterDimController {

    private final CenterDimService centerDimService;

    @GetMapping
    public ResponseEntity<List<CenterDimResponse>> getAllCenters() {
        return ResponseEntity.ok(centerDimService.getAllCenters());
    }

}