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

import java.time.LocalDateTime;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.erasmProject.dto.AuditLogDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.AuditLogService;

@WebMvcTest(AuditLogController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class AuditLogControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuditLogService auditLogService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddAuditLog() throws Exception {

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAuditId(1);
        dto.setAction("CREATE");
        dto.setCreatedDate(LocalDateTime.now());
        dto.setModifiedDate(LocalDateTime.now());

        when(auditLogService.saveAuditLog(any(AuditLogDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(post("/auditlogs/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.auditId").value(1))
                .andExpect(jsonPath("$.action").value("CREATE"));
    }

    @Test
    void testGetAuditLog() throws Exception {

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAuditId(1);
        dto.setAction("CREATE");

        when(auditLogService.getAuditLogById(1))
                .thenReturn(dto);

        mockMvc.perform(get("/auditlogs/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.auditId").value(1));
    }

    @Test
    void testGetAllAuditLogs() throws Exception {

        AuditLogDTO a1 = new AuditLogDTO();
        a1.setAuditId(1);

        AuditLogDTO a2 = new AuditLogDTO();
        a2.setAuditId(2);

        when(auditLogService.getAllAuditLogs())
                .thenReturn(Arrays.asList(a1, a2));

        mockMvc.perform(get("/auditlogs/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateAuditLog() throws Exception {

        AuditLogDTO dto = new AuditLogDTO();
        dto.setAuditId(1);
        dto.setAction("UPDATE");
        dto.setCreatedDate(LocalDateTime.now());
        dto.setModifiedDate(LocalDateTime.now());

        when(auditLogService.updateAuditLog(any(Integer.class), any(AuditLogDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(put("/auditlogs/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.action").value("UPDATE"));
    }

    @Test
    void testDeleteAuditLog() throws Exception {

        doNothing().when(auditLogService).deleteAuditLog(1);

        mockMvc.perform(delete("/auditlogs/delete/1"))
                .andExpect(status().isOk());
    }
}