package com.master.service.mdm.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.master.service.mdm.model.request.OrganizationDimRequest;
import com.master.service.mdm.model.response.OrganizationDimResponse;
import com.master.service.mdm.service.OrganizationDimService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrganizationDimController.class)
@AutoConfigureMockMvc(addFilters = false) // disables Spring Security filters
@Import(OrganizationDimControllerTest.MockServiceConfig.class)
class OrganizationDimControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OrganizationDimService organizationDimService;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class MockServiceConfig {
        @Bean
        public OrganizationDimService organizationDimService() {
            return Mockito.mock(OrganizationDimService.class);
        }
    }

    // ======= GET /organizations =======
    @Test
    void getAllOrganizations_shouldReturnList() throws Exception {
        OrganizationDimResponse response = OrganizationDimResponse.builder()
                .organizationId(1)
                .organizationName("Org A")
                .build();

        Mockito.when(organizationDimService.getAllOrganizations()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/mdm/organizations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].organizationId").value(1))
                .andExpect(jsonPath("$[0].organizationName").value("Org A"));
    }

    // ======= GET /organization/{id} =======
    @Test
    void getOrganizationById_shouldReturnOrganization() throws Exception {
        OrganizationDimResponse response = OrganizationDimResponse.builder()
                .organizationId(2)
                .organizationName("Org B")
                .build();

        Mockito.when(organizationDimService.getOrganizationById(2)).thenReturn(response);

        mockMvc.perform(get("/api/mdm/organization/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.organizationId").value(2))
                .andExpect(jsonPath("$.organizationName").value("Org B"));
    }

    @Test
    void getOrganizationById_shouldReturnBadRequestForInvalidId() throws Exception {
        Mockito.when(organizationDimService.getOrganizationById(999))
                .thenThrow(new IllegalArgumentException("Organization not found with ID: 999"));

        mockMvc.perform(get("/api/mdm/organization/999"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Organization not found with ID: 999"));
    }

    // ======= POST /organization =======
    @Test
    void saveOrganization_shouldReturnCreatedOrganization() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org X");

        OrganizationDimResponse response = OrganizationDimResponse.builder()
                .organizationId(101)
                .organizationName("Org X")
                .build();

        Mockito.when(organizationDimService.saveOrganization(any())).thenReturn(response);

        mockMvc.perform(post("/api/mdm/organization")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/mdm/organization/101")))
                .andExpect(jsonPath("$.organizationId").value(101))
                .andExpect(jsonPath("$.organizationName").value("Org X"));
    }

    @Test
    void saveOrganization_shouldReturnBadRequestForBlankName() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName(""); // Invalid blank name

        mockMvc.perform(post("/api/mdm/organization")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"))
                .andExpect(jsonPath("$.message").value(containsString("organizationName")));
    }

    @Test
    void saveOrganization_shouldReturnBadRequestForDuplicateName() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Org Duplicate");

        Mockito.when(organizationDimService.saveOrganization(any()))
                .thenThrow(new IllegalArgumentException("Organization already exists"));

        mockMvc.perform(post("/api/mdm/organization")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Organization already exists"));
    }

    // ======= PUT /organization/{id} =======
    @Test
    void updateOrganization_shouldReturnUpdatedOrganization() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("Updated Org");

        OrganizationDimResponse response = OrganizationDimResponse.builder()
                .organizationId(5)
                .organizationName("Updated Org")
                .build();

        Mockito.when(organizationDimService.updateOrganization(eq(5), any())).thenReturn(response);

        mockMvc.perform(put("/api/mdm/organization/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.organizationId").value(5))
                .andExpect(jsonPath("$.organizationName").value("Updated Org"));
    }

    @Test
    void updateOrganization_shouldReturnBadRequestForBlankName() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName(""); // Invalid blank name

        mockMvc.perform(put("/api/mdm/organization/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"))
                .andExpect(jsonPath("$.message").value(containsString("organizationName")));
    }

    @Test
    void updateOrganization_shouldReturnBadRequestForInvalidId() throws Exception {
        OrganizationDimRequest request = new OrganizationDimRequest();
        request.setOrganizationName("New Org");

        Mockito.when(organizationDimService.updateOrganization(eq(999), any()))
                .thenThrow(new IllegalArgumentException("Organization not found with ID: 999"));

        mockMvc.perform(put("/api/mdm/organization/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Organization not found with ID: 999"));
    }
}