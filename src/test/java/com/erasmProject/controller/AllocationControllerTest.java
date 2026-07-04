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
import com.erasmProject.dto.AllocationDTO;
import com.erasmProject.enums.AllocationStatus;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.AllocationService;

@WebMvcTest(AllocationController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class AllocationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AllocationService allocationService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddAllocation() throws Exception {

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationId(1);
        dto.setAllocationPercentage(100);
        dto.setStatus(AllocationStatus.ALLOCATED);

        when(allocationService.saveAllocation(any(AllocationDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(post("/allocations/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.allocationId").value(1))
                .andExpect(jsonPath("$.allocationPercentage").value(100));
    }

    @Test
    void testGetAllocation() throws Exception {

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationId(1);
        dto.setAllocationPercentage(100);
        dto.setStatus(AllocationStatus.ALLOCATED);

        when(allocationService.getAllocationById(1))
                .thenReturn(dto);

        mockMvc.perform(get("/allocations/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.allocationId").value(1));
    }

    @Test
    void testGetAllAllocations() throws Exception {

        AllocationDTO a1 = new AllocationDTO();
        a1.setAllocationId(1);

        AllocationDTO a2 = new AllocationDTO();
        a2.setAllocationId(2);

        when(allocationService.getAllAllocations())
                .thenReturn(Arrays.asList(a1, a2));

        mockMvc.perform(get("/allocations/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateAllocation() throws Exception {

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationId(1);
        dto.setAllocationPercentage(80);
        dto.setStatus(AllocationStatus.ALLOCATED);

        when(allocationService.updateAllocation(any(Integer.class), any(AllocationDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(put("/allocations/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.allocationPercentage").value(80));
    }

    @Test
    void testDeleteAllocation() throws Exception {

        doNothing().when(allocationService).deleteAllocation(1);

        mockMvc.perform(delete("/allocations/delete/1"))
                .andExpect(status().isOk());
    }
}