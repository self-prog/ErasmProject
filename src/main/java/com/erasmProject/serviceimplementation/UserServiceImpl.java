package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.UserDTO;
import com.erasmProject.entity.User;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.RoleMapper;
import com.erasmProject.mapper.UserMapper;
import com.erasmProject.repository.UserRepository;
import com.erasmProject.service.UserService;
@Service
public class UserServiceImpl implements UserService{
	private static final Logger logger =
            LoggerFactory.getLogger(UserServiceImpl.class);
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private UserMapper userMapper;
	@Autowired
	private RoleMapper roleMapper;
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserDTO saveUser(UserDTO userDTO) {
		if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
		    throw new DuplicateResourceException("Email already exists.");
		}
		logger.info("Creating new user with email: {}", userDTO.getEmail());
	    User user = userMapper.toEntity(userDTO);
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    User savedUser = userRepository.save(user);
	    logger.info("User created successfully with ID: {}", savedUser.getUserId());
	    return userMapper.toDTO(savedUser);
	}

	@Override
	public UserDTO updateUser(Integer userId, UserDTO userDTO) {
		logger.info("Updating user with ID: {}", userId);
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + userId));
	    user.setEmail(userDTO.getEmail());
	    user.setRole(roleMapper.toEntity(userDTO.getRole()));
	    User updatedUser = userRepository.save(user);
	    logger.info("User updated successfully.");
	    return userMapper.toDTO(updatedUser);
	}

	@Override
	public void deleteUser(Integer userId) {
		logger.info("Deleting user with ID: {}", userId);
		userRepository.deleteById(userId);
		logger.info("User deleted successfully.");
	}

	@Override
	public UserDTO getUserById(Integer userId) {
		logger.info("Fetching user with ID: {}", userId);
		User user = userRepository.findById(userId)
		        .orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + userId));
	    return userMapper.toDTO(user);
	}

	@Override
	public List<UserDTO> getAllUsers() {
		logger.info("Fetching all users.");
	    List<User> userList = userRepository.findAll();
		List<UserDTO> userDTOList = userList.stream()
		        .map(user -> userMapper.toDTO(user)).collect(Collectors.toList());

		return userDTOList;
	}

}
