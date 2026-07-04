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
import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.ProjectService;

@WebMvcTest(ProjectController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class ProjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectService projectService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddProject() throws Exception {

        ProjectDTO project = new ProjectDTO();
        project.setProjectId(1);
        project.setProjectName("ERP");

        when(projectService.saveProject(any(ProjectDTO.class)))
                .thenReturn(project);

        mockMvc.perform(post("/projects/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(project)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(1))
                .andExpect(jsonPath("$.projectName").value("ERP"));
    }

    @Test
    void testGetProject() throws Exception {

        ProjectDTO project = new ProjectDTO();
        project.setProjectId(1);
        project.setProjectName("ERP");

        when(projectService.getProjectById(1))
                .thenReturn(project);

        mockMvc.perform(get("/projects/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(1))
                .andExpect(jsonPath("$.projectName").value("ERP"));
    }

    @Test
    void testGetAllProjects() throws Exception {

        ProjectDTO p1 = new ProjectDTO();
        p1.setProjectId(1);

        ProjectDTO p2 = new ProjectDTO();
        p2.setProjectId(2);

        when(projectService.getAllProjects())
                .thenReturn(Arrays.asList(p1, p2));

        mockMvc.perform(get("/projects/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateProject() throws Exception {

        ProjectDTO project = new ProjectDTO();
        project.setProjectId(1);
        project.setProjectName("Updated Project");

        when(projectService.updateProject(any(Integer.class), any(ProjectDTO.class)))
                .thenReturn(project);

        mockMvc.perform(put("/projects/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(project)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectName").value("Updated Project"));
    }

    @Test
    void testDeleteProject() throws Exception {

        doNothing().when(projectService).deleteProject(1);

        mockMvc.perform(delete("/projects/delete/1"))
                .andExpect(status().isOk());
    }
}