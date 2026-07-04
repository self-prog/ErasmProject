package com.erasmProject.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.erasmProject.dto.ResourceRequestDTO;
import com.erasmProject.enums.RequestStatus;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.ResourceRequestService;

@WebMvcTest(ResourceRequestController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class ResourceRequestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ResourceRequestService resourceRequestService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddResourceRequest() throws Exception {

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setRequestId(1);
        dto.setRequiredCount(5);
        dto.setStatus(RequestStatus.SUBMITTED);

        when(resourceRequestService.saveResourceRequest(any(ResourceRequestDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(post("/resource-requests/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requestId").value(1))
                .andExpect(jsonPath("$.requiredCount").value(5));
    }

    @Test
    void testGetResourceRequest() throws Exception {

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setRequestId(1);
        dto.setRequiredCount(5);
        dto.setStatus(RequestStatus.SUBMITTED);

        when(resourceRequestService.getResourceRequestById(1))
                .thenReturn(dto);

        mockMvc.perform(get("/resource-requests/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requestId").value(1));
    }

    @Test
    void testGetAllResourceRequests() throws Exception {

        ResourceRequestDTO r1 = new ResourceRequestDTO();
        r1.setRequestId(1);

        ResourceRequestDTO r2 = new ResourceRequestDTO();
        r2.setRequestId(2);

        when(resourceRequestService.getAllResourceRequests())
                .thenReturn(Arrays.asList(r1, r2));

        mockMvc.perform(get("/resource-requests/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateResourceRequest() throws Exception {

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setRequestId(1);
        dto.setRequiredCount(8);
        dto.setStatus(RequestStatus.APPROVED);

        when(resourceRequestService.updateResourceRequest(any(Integer.class), any(ResourceRequestDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(put("/resource-requests/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requiredCount").value(8));
    }

    @Test
    void testDeleteResourceRequest() throws Exception {

        doNothing().when(resourceRequestService).deleteResourceRequest(1);

        mockMvc.perform(delete("/resource-requests/delete/1"))
                .andExpect(status().isOk());
    }
}