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

import java.time.LocalDate;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.erasmProject.dto.CertificationDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.CertificationService;

@WebMvcTest(CertificationController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class CertificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CertificationService certificationService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddCertification() throws Exception {

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationId(1);
        dto.setCertificationName("Java SE");
        dto.setIssuingOrganization("Oracle");
        dto.setIssueDate(LocalDate.now());
        dto.setExpiryDate(LocalDate.now().plusYears(3));

        when(certificationService.saveCertification(any(CertificationDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(post("/certifications/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.certificationId").value(1))
                .andExpect(jsonPath("$.certificationName").value("Java SE"));
    }

    @Test
    void testGetCertification() throws Exception {

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationId(1);
        dto.setCertificationName("Java SE");

        when(certificationService.getCertificationById(1))
                .thenReturn(dto);

        mockMvc.perform(get("/certifications/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.certificationId").value(1));
    }

    @Test
    void testGetAllCertifications() throws Exception {

        CertificationDTO c1 = new CertificationDTO();
        c1.setCertificationId(1);

        CertificationDTO c2 = new CertificationDTO();
        c2.setCertificationId(2);

        when(certificationService.getAllCertifications())
                .thenReturn(Arrays.asList(c1, c2));

        mockMvc.perform(get("/certifications/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateCertification() throws Exception {

        CertificationDTO dto = new CertificationDTO();
        dto.setCertificationId(1);
        dto.setCertificationName("Spring Professional");

        when(certificationService.updateCertification(any(Integer.class), any(CertificationDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(put("/certifications/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.certificationName").value("Spring Professional"));
    }

    @Test
    void testDeleteCertification() throws Exception {

        doNothing().when(certificationService).deleteCertification(1);

        mockMvc.perform(delete("/certifications/delete/1"))
                .andExpect(status().isOk());
    }
}