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
import com.erasmProject.dto.RoleDTO;
import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
import com.erasmProject.service.RoleService;

@WebMvcTest(RoleController.class)
@org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc(addFilters = false)
class RoleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RoleService roleService;
    @MockBean
    private JwtFilter jwtFilter;

    @MockBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddRole() throws Exception {

        RoleDTO role = new RoleDTO();
        role.setRoleId(1);
        role.setRoleName("ADMIN");

        when(roleService.saveRole(any(RoleDTO.class))).thenReturn(role);

        mockMvc.perform(post("/roles/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(role)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roleId").value(1))
                .andExpect(jsonPath("$.roleName").value("ADMIN"));
    }

    @Test
    void testGetRole() throws Exception {

        RoleDTO role = new RoleDTO();
        role.setRoleId(1);
        role.setRoleName("ADMIN");

        when(roleService.getRoleById(1)).thenReturn(role);

        mockMvc.perform(get("/roles/details/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roleId").value(1))
                .andExpect(jsonPath("$.roleName").value("ADMIN"));
    }

    @Test
    void testGetAllRoles() throws Exception {

        RoleDTO r1 = new RoleDTO();
        r1.setRoleId(1);
        r1.setRoleName("ADMIN");

        RoleDTO r2 = new RoleDTO();
        r2.setRoleId(2);
        r2.setRoleName("EMPLOYEE");

        when(roleService.getAllRoles()).thenReturn(Arrays.asList(r1, r2));

        mockMvc.perform(get("/roles/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void testUpdateRole() throws Exception {

        RoleDTO role = new RoleDTO();
        role.setRoleId(1);
        role.setRoleName("MANAGER");

        when(roleService.updateRole(any(Integer.class), any(RoleDTO.class)))
                .thenReturn(role);

        mockMvc.perform(put("/roles/update/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(role)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roleName").value("MANAGER"));
    }

    @Test
    void testDeleteRole() throws Exception {

        doNothing().when(roleService).deleteRole(1);

        mockMvc.perform(delete("/roles/delete/1"))
                .andExpect(status().isOk());
    }
}