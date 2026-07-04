package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.UserDTO;

public interface UserService {
	UserDTO saveUser(UserDTO userDTO);
    UserDTO updateUser(Integer userId, UserDTO userDTO);
	void deleteUser(Integer userId);
	UserDTO getUserById(Integer userId);
	List<UserDTO> getAllUsers();

}
