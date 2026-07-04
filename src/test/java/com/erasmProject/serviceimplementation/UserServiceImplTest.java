package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.erasmProject.dto.RoleDTO;
import com.erasmProject.dto.UserDTO;
import com.erasmProject.entity.Role;
import com.erasmProject.entity.User;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.RoleMapper;
import com.erasmProject.mapper.UserMapper;
import com.erasmProject.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private RoleMapper roleMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void testSaveUser() {

        UserDTO userDTO = new UserDTO();
        userDTO.setEmail("admin@gmail.com");
        userDTO.setPassword("admin123");

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleId(1);
        roleDTO.setRoleName("ADMIN");
        userDTO.setRole(roleDTO);

        User user = new User();
        user.setEmail("admin@gmail.com");
        user.setPassword("admin123");

        User savedUser = new User();
        savedUser.setUserId(1);
        savedUser.setEmail("admin@gmail.com");
        savedUser.setPassword("encodedPassword");

        UserDTO savedDTO = new UserDTO();
        savedDTO.setUserId(1);
        savedDTO.setEmail("admin@gmail.com");

        when(userRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.empty());

        when(userMapper.toEntity(userDTO))
                .thenReturn(user);

        when(passwordEncoder.encode("admin123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        when(userMapper.toDTO(savedUser))
                .thenReturn(savedDTO);

        UserDTO result = userService.saveUser(userDTO);

        assertEquals(1, result.getUserId());
        assertEquals("admin@gmail.com", result.getEmail());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void testSaveUser_EmailAlreadyExists() {

        UserDTO userDTO = new UserDTO();
        userDTO.setEmail("admin@gmail.com");

        User user = new User();
        user.setEmail("admin@gmail.com");

        when(userRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.of(user));

        assertThrows(DuplicateResourceException.class,
                () -> userService.saveUser(userDTO));

        verify(userRepository).findByEmail("admin@gmail.com");
    }

    @Test
    void testGetUserById() {

        User user = new User();
        user.setUserId(1);
        user.setEmail("admin@gmail.com");

        UserDTO dto = new UserDTO();
        dto.setUserId(1);
        dto.setEmail("admin@gmail.com");

        when(userRepository.findById(1))
                .thenReturn(Optional.of(user));

        when(userMapper.toDTO(user))
                .thenReturn(dto);

        UserDTO result = userService.getUserById(1);

        assertEquals(1, result.getUserId());
        assertEquals("admin@gmail.com", result.getEmail());
    }

    @Test
    void testGetUserById_NotFound() {

        when(userRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> userService.getUserById(1));
    }

    @Test
    void testUpdateUser() {

        User existingUser = new User();
        existingUser.setUserId(1);
        existingUser.setEmail("old@gmail.com");

        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleId(1);
        roleDTO.setRoleName("ADMIN");

        UserDTO userDTO = new UserDTO();
        userDTO.setEmail("new@gmail.com");
        userDTO.setRole(roleDTO);

        Role role = new Role();
        role.setRoleId(1);
        role.setRoleName("ADMIN");

        User updatedUser = new User();
        updatedUser.setUserId(1);
        updatedUser.setEmail("new@gmail.com");
        updatedUser.setRole(role);

        UserDTO updatedDTO = new UserDTO();
        updatedDTO.setUserId(1);
        updatedDTO.setEmail("new@gmail.com");
        updatedDTO.setRole(roleDTO);

        when(userRepository.findById(1))
                .thenReturn(Optional.of(existingUser));

        when(roleMapper.toEntity(roleDTO))
                .thenReturn(role);

        when(userRepository.save(existingUser))
                .thenReturn(updatedUser);

        when(userMapper.toDTO(updatedUser))
                .thenReturn(updatedDTO);

        UserDTO result = userService.updateUser(1, userDTO);

        assertEquals("new@gmail.com", result.getEmail());

        verify(userRepository).save(existingUser);
    }

    @Test
    void testUpdateUser_NotFound() {

        UserDTO userDTO = new UserDTO();

        when(userRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> userService.updateUser(1, userDTO));
    }

    @Test
    void testDeleteUser() {

        userService.deleteUser(1);

        verify(userRepository).deleteById(1);
    }

}