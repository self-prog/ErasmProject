package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.RoleDTO;
import com.erasmProject.entity.Role;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.RoleMapper;
import com.erasmProject.repository.RoleRepository;

@ExtendWith(MockitoExtension.class)
public class RoleServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private RoleMapper roleMapper;

    @InjectMocks
    private RoleServiceImpl roleService;

    @Test
    void testSaveRole() {

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleId(1);
        roleDTO.setRoleName("ADMIN");

        Role role = new Role();
        role.setRoleId(1);
        role.setRoleName("ADMIN");

        when(roleRepository.existsByRoleName("ADMIN"))
                .thenReturn(false);

        when(roleMapper.toEntity(roleDTO))
                .thenReturn(role);

        when(roleRepository.save(role))
                .thenReturn(role);

        when(roleMapper.toDTO(role))
                .thenReturn(roleDTO);

        RoleDTO result = roleService.saveRole(roleDTO);

        assertEquals(1, result.getRoleId());
        assertEquals("ADMIN", result.getRoleName());

        verify(roleRepository).save(role);
    }

    @Test
    void testSaveRole_DuplicateRole() {

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleName("ADMIN");

        when(roleRepository.existsByRoleName("ADMIN"))
                .thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> roleService.saveRole(roleDTO));

        verify(roleRepository).existsByRoleName("ADMIN");
    }

    @Test
    void testGetRoleById() {

        Role role = new Role();
        role.setRoleId(1);
        role.setRoleName("ADMIN");

        RoleDTO dto = new RoleDTO();
        dto.setRoleId(1);
        dto.setRoleName("ADMIN");

        when(roleRepository.findById(1))
                .thenReturn(Optional.of(role));

        when(roleMapper.toDTO(role))
                .thenReturn(dto);

        RoleDTO result = roleService.getRoleById(1);

        assertEquals(1, result.getRoleId());
        assertEquals("ADMIN", result.getRoleName());
    }

    @Test
    void testGetRoleById_NotFound() {

        when(roleRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> roleService.getRoleById(1));
    }

    @Test
    void testUpdateRole() {

        Role existingRole = new Role();
        existingRole.setRoleId(1);
        existingRole.setRoleName("USER");

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleId(1);
        roleDTO.setRoleName("ADMIN");

        Role updatedRole = new Role();
        updatedRole.setRoleId(1);
        updatedRole.setRoleName("ADMIN");

        RoleDTO updatedDTO = new RoleDTO();
        updatedDTO.setRoleId(1);
        updatedDTO.setRoleName("ADMIN");

        when(roleRepository.findById(1))
                .thenReturn(Optional.of(existingRole));

        when(roleRepository.save(existingRole))
                .thenReturn(updatedRole);

        when(roleMapper.toDTO(updatedRole))
                .thenReturn(updatedDTO);

        RoleDTO result = roleService.updateRole(1, roleDTO);

        assertEquals("ADMIN", result.getRoleName());

        verify(roleRepository).save(existingRole);
    }

    @Test
    void testUpdateRole_NotFound() {

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleName("ADMIN");

        when(roleRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> roleService.updateRole(1, roleDTO));
    }

    @Test
    void testDeleteRole() {

        roleService.deleteRole(1);

        verify(roleRepository).deleteById(1);
    }

    @Test
    void testGetAllRoles() {

        Role role1 = new Role();
        role1.setRoleId(1);
        role1.setRoleName("ADMIN");

        Role role2 = new Role();
        role2.setRoleId(2);
        role2.setRoleName("USER");

        RoleDTO dto1 = new RoleDTO();
        dto1.setRoleId(1);
        dto1.setRoleName("ADMIN");

        RoleDTO dto2 = new RoleDTO();
        dto2.setRoleId(2);
        dto2.setRoleName("USER");

        when(roleRepository.findAll())
                .thenReturn(Arrays.asList(role1, role2));

        when(roleMapper.toDTO(role1))
                .thenReturn(dto1);

        when(roleMapper.toDTO(role2))
                .thenReturn(dto2);

        List<RoleDTO> result = roleService.getAllRoles();

        assertEquals(2, result.size());
        assertEquals("ADMIN", result.get(0).getRoleName());
        assertEquals("USER", result.get(1).getRoleName());

        verify(roleRepository).findAll();
    }
}