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
import com.erasmProject.dto.SkillDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.SkillService;

@WebMvcTest(SkillController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class SkillControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SkillService skillService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddSkill() throws Exception {

        SkillDTO skill = new SkillDTO();
        skill.setSkillId(1);
        skill.setSkillName("Java");
        skill.setDescription("Core Java");

        when(skillService.saveSkill(any(SkillDTO.class))).thenReturn(skill);

        mockMvc.perform(post("/skills/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(skill)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skillId").value(1))
                .andExpect(jsonPath("$.skillName").value("Java"));
    }

    @Test
    void testGetSkill() throws Exception {

        SkillDTO skill = new SkillDTO();
        skill.setSkillId(1);
        skill.setSkillName("Java");

        when(skillService.getSkillById(1)).thenReturn(skill);

        mockMvc.perform(get("/skills/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skillId").value(1))
                .andExpect(jsonPath("$.skillName").value("Java"));
    }

    @Test
    void testGetAllSkills() throws Exception {

        SkillDTO s1 = new SkillDTO();
        s1.setSkillId(1);
        s1.setSkillName("Java");

        SkillDTO s2 = new SkillDTO();
        s2.setSkillId(2);
        s2.setSkillName("Spring");

        when(skillService.getAllSkills())
                .thenReturn(Arrays.asList(s1, s2));

        mockMvc.perform(get("/skills/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateSkill() throws Exception {

        SkillDTO skill = new SkillDTO();
        skill.setSkillId(1);
        skill.setSkillName("Spring Boot");

        when(skillService.updateSkill(any(Integer.class), any(SkillDTO.class)))
                .thenReturn(skill);

        mockMvc.perform(put("/skills/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(skill)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skillName").value("Spring Boot"));
    }

    @Test
    void testDeleteSkill() throws Exception {

        doNothing().when(skillService).deleteSkill(1);

        mockMvc.perform(delete("/skills/delete/1"))
                .andExpect(status().isOk());
    }
}