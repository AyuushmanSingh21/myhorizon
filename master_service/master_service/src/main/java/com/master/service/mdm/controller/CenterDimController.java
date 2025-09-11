package com.master.service.mdm.controller;

import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.request.UpdateCenterNameRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.service.CenterDimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/mdm")
@RequiredArgsConstructor
public class CenterDimController {

    private final CenterDimService centerDimService;

    @GetMapping("/centers")
    public ResponseEntity<List<CenterDimResponse>> getAllCenters() {
        return ResponseEntity.ok(centerDimService.getAllCenters());
    }

    @PostMapping("/center")
    public ResponseEntity<CenterDimResponse> saveCenter(@Valid @RequestBody CenterDimRequest request) {
        CenterDimResponse response = centerDimService.saveCenter(request);
        return ResponseEntity.created(URI.create("/api/mdm/center/" + response.getCenterId()))
                .body(response);
    }

    @PutMapping("/center/{id}")
    public ResponseEntity<CenterDimResponse> updateCenterName(
            @PathVariable("id") Integer centerId,
            @Valid @RequestBody UpdateCenterNameRequest request
    ) {
        CenterDimResponse response = centerDimService.updateCenterName(centerId, request.getCenterName());        return ResponseEntity.ok(response);
    }

    @GetMapping("/center/{id}")
    public ResponseEntity<CenterDimResponse> getCenterById(@PathVariable("id") Integer centerId) {
        CenterDimResponse response = centerDimService.getCenterById(centerId);
        return ResponseEntity.ok(response);
    }
}