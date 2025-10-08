package com.master.service.mdm.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.master.service.mdm.model.request.CenterDimRequest;
import com.master.service.mdm.model.request.UpdateCenterNameRequest;
import com.master.service.mdm.model.response.CenterDimResponse;
import com.master.service.mdm.service.CenterDimService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CenterDimController.class)
@AutoConfigureMockMvc(addFilters = false) // disables Spring Security filters
@Import(CenterDimControllerTest.MockServiceConfig.class)
class CenterDimControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CenterDimService centerDimService;

    @Autowired
    private ObjectMapper objectMapper;

    @TestConfiguration
    static class MockServiceConfig {
        @Bean
        public CenterDimService centerDimService() {
            return Mockito.mock(CenterDimService.class);
        }
    }

    @Test
    void getAllCenters_shouldReturnList() throws Exception {
        CenterDimResponse response = CenterDimResponse.builder()
                .centerId(1)
                .centerCode("C0001")
                .centerName("Center A")
                .cityId(100)
                .cityName("Delhi")
                .stateName("Delhi")
                .countryName("India")
                .zipCode(110001)
                .build();

        Mockito.when(centerDimService.getAllCenters()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/mdm/centers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].centerCode").value("C0001"))
                .andExpect(jsonPath("$[0].centerName").value("Center A"));
    }

    @Test
    void saveCenter_shouldReturnCreatedCenter() throws Exception {
        CenterDimRequest request = CenterDimRequest.builder()
                .centerName("Center X")
                .cityName("Gurugram")
                .stateName("Haryana")
                .countryName("India")
                .zipCode(122001)
                .build();

        CenterDimResponse response = CenterDimResponse.builder()
                .centerId(101)
                .centerCode("C0101")
                .centerName("Center X")
                .cityId(501)
                .cityName("Gurugram")
                .stateName("Haryana")
                .countryName("India")
                .zipCode(122001)
                .build();

        Mockito.when(centerDimService.saveCenter(any())).thenReturn(response);

        mockMvc.perform(post("/api/mdm/center")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/api/mdm/center/101")))
                .andExpect(jsonPath("$.centerCode").value("C0101"))
                .andExpect(jsonPath("$.centerName").value("Center X"));
    }

    @Test
    void updateCenterName_shouldReturnUpdatedCenter() throws Exception {
        UpdateCenterNameRequest request = UpdateCenterNameRequest.builder()
                .centerName("Updated Center")
                .build();

        CenterDimResponse response = CenterDimResponse.builder()
                .centerId(5)
                .centerCode("C0005")
                .centerName("Updated Center")
                .cityId(200)
                .cityName("Mumbai")
                .stateName("Maharashtra")
                .countryName("India")
                .zipCode(400001)
                .build();

        Mockito.when(centerDimService.updateCenterName(eq(5), eq("Updated Center"))).thenReturn(response);

        mockMvc.perform(put("/api/mdm/center/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.centerCode").value("C0005"))
                .andExpect(jsonPath("$.centerName").value("Updated Center"));
    }

    @Test
    void getCenterById_shouldReturnCenter() throws Exception {
        CenterDimResponse response = CenterDimResponse.builder()
                .centerId(3)
                .centerCode("C0003")
                .centerName("Center 3")
                .cityId(300)
                .cityName("Chennai")
                .stateName("Tamil Nadu")
                .countryName("India")
                .zipCode(600001)
                .build();

        Mockito.when(centerDimService.getCenterById(3)).thenReturn(response);

        mockMvc.perform(get("/api/mdm/center/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.centerCode").value("C0003"))
                .andExpect(jsonPath("$.centerName").value("Center 3"));
    }

    @Test
    void getCenterById_shouldReturnBadRequestForInvalidId() throws Exception {
        Mockito.when(centerDimService.getCenterById(999))
                .thenThrow(new IllegalArgumentException("Center not found"));

        mockMvc.perform(get("/api/mdm/center/999"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Center not found"));
    }

    @Test
    void getCenterById_shouldReturnInternalServerErrorForUnexpectedException() throws Exception {
        Mockito.when(centerDimService.getCenterById(500))
                .thenThrow(new RuntimeException("Unexpected error occurred"));

        mockMvc.perform(get("/api/mdm/center/500"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Internal Server Error"))
                .andExpect(jsonPath("$.message").value("Unexpected error occurred"))
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.path").value("/api/mdm/center/500"));
    }
}