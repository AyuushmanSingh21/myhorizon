package com.master.service.mdm.controller;

import com.master.service.mdm.model.request.OrganizationDimRequest;
import com.master.service.mdm.model.response.OrganizationDimResponse;
import com.master.service.mdm.service.OrganizationDimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/mdm")
@RequiredArgsConstructor
public class OrganizationDimController {

    private final OrganizationDimService organizationDimService;

    @GetMapping("/organizations")
    public ResponseEntity<List<OrganizationDimResponse>> getAllOrganizations() {
        return ResponseEntity.ok(organizationDimService.getAllOrganizations());
    }

    @GetMapping("/organization/{id}")
    public ResponseEntity<OrganizationDimResponse> getOrganizationById(@PathVariable Integer id) {
        return ResponseEntity.ok(organizationDimService.getOrganizationById(id));
    }

    @PostMapping("/organization")
    public ResponseEntity<OrganizationDimResponse> saveOrganization(@Valid @RequestBody OrganizationDimRequest request) {
        OrganizationDimResponse saved = organizationDimService.saveOrganization(request);
        return ResponseEntity.created(URI.create("/api/mdm/organization/" + saved.getOrganizationId()))
                .body(saved);
    }

    @PutMapping("/organization/{id}")
    public ResponseEntity<OrganizationDimResponse> updateOrganization(
            @PathVariable Integer id,
            @Valid @RequestBody OrganizationDimRequest request) {
        return ResponseEntity.ok(organizationDimService.updateOrganization(id, request));
    }
}