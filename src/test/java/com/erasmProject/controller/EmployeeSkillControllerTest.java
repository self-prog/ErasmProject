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
import com.erasmProject.dto.EmployeeSkillDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.EmployeeSkillService;

@WebMvcTest(EmployeeSkillController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class EmployeeSkillControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeSkillService employeeSkillService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddEmployeeSkill() throws Exception {

        EmployeeSkillDTO dto = new EmployeeSkillDTO();
        dto.setEmployeeSkillId(1);

        when(employeeSkillService.saveEmployeeSkill(any(EmployeeSkillDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(post("/employee-skills/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeSkillId").value(1));
    }

    @Test
    void testGetEmployeeSkill() throws Exception {

        EmployeeSkillDTO dto = new EmployeeSkillDTO();
        dto.setEmployeeSkillId(1);

        when(employeeSkillService.getEmployeeSkillById(1))
                .thenReturn(dto);

        mockMvc.perform(get("/employee-skills/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeSkillId").value(1));
    }

    @Test
    void testGetAllEmployeeSkills() throws Exception {

        EmployeeSkillDTO d1 = new EmployeeSkillDTO();
        d1.setEmployeeSkillId(1);

        EmployeeSkillDTO d2 = new EmployeeSkillDTO();
        d2.setEmployeeSkillId(2);

        when(employeeSkillService.getAllEmployeeSkills())
                .thenReturn(Arrays.asList(d1, d2));

        mockMvc.perform(get("/employee-skills/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateEmployeeSkill() throws Exception {

        EmployeeSkillDTO dto = new EmployeeSkillDTO();
        dto.setEmployeeSkillId(1);

        when(employeeSkillService.updateEmployeeSkill(any(Integer.class), any(EmployeeSkillDTO.class)))
                .thenReturn(dto);

        mockMvc.perform(put("/employee-skills/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeSkillId").value(1));
    }

    @Test
    void testDeleteEmployeeSkill() throws Exception {

        doNothing().when(employeeSkillService).deleteEmployeeSkill(1);

        mockMvc.perform(delete("/employee-skills/delete/1"))
                .andExpect(status().isOk());
    }
}