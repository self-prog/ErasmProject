package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.UserDTO;
import com.erasmProject.entity.User;

@Component
public class UserMapper {

    @Autowired
    private RoleMapper roleMapper;

    public UserDTO toDTO(User user) {

        UserDTO userDTO = new UserDTO();

        userDTO.setUserId(user.getUserId());
        userDTO.setEmail(user.getEmail());
        userDTO.setPassword(user.getPassword());
        userDTO.setRole(roleMapper.toDTO(user.getRole()));

        return userDTO;
    }

    public User toEntity(UserDTO userDTO) {

        User user = new User();

        user.setUserId(userDTO.getUserId());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setRole(roleMapper.toEntity(userDTO.getRole()));

        return user;
    }

}