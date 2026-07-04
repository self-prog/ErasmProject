package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.RoleDTO;
import com.erasmProject.entity.Role;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.RoleMapper;
import com.erasmProject.repository.RoleRepository;
import com.erasmProject.service.RoleService;
@Service
public class RoleServiceImpl  implements RoleService {
	
	private static final Logger logger =
	        LoggerFactory.getLogger(RoleServiceImpl.class);
	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private RoleMapper roleMapper;

	@Override
	public RoleDTO saveRole(RoleDTO roleDTO) {
		if (roleRepository.existsByRoleName(roleDTO.getRoleName())) {
	        throw new DuplicateResourceException("Role already exists.");
	    }
		
		logger.info("Creating new role: {}", roleDTO.getRoleName());
	    Role role = roleMapper.toEntity(roleDTO);
	    Role savedRole = roleRepository.save(role);
	    logger.info("Role created successfully.");
	    return roleMapper.toDTO(savedRole);
	}

	@Override
	public RoleDTO updateRole(Integer roleId, RoleDTO roleDTO) {
		logger.info("Updating role with ID: {}", roleId);
		Role role = roleRepository.findById(roleId).orElseThrow(() -> new ResourceNotFoundException("Role not found with id : " + roleId));
	    role.setRoleName(roleDTO.getRoleName());
	    Role updatedRole = roleRepository.save(role);
	    logger.info("Role updated successfully.");
	    return roleMapper.toDTO(updatedRole);
	}

	@Override
	public void deleteRole(Integer roleId) {
		logger.info("Deleting role with ID: {}", roleId);
		 roleRepository.deleteById(roleId);
		 logger.info("Role deleted successfully.");

		
	}

	@Override
	public RoleDTO getRoleById(Integer roleId) {
		logger.info("Fetching role with ID: {}", roleId);
		 Role role =roleRepository.findById(roleId)
			        .orElseThrow(() -> new ResourceNotFoundException("Role not found with id : " + roleId));
         return roleMapper.toDTO(role);
	}

	@Override
	public List<RoleDTO> getAllRoles() {
		logger.info("Fetching all roles.");
		List<Role> roleList = roleRepository.findAll();
	    List<RoleDTO> roleDTOList = roleList.stream()
	            .map(role -> roleMapper.toDTO(role)).collect(Collectors.toList());

	    return roleDTOList;

	    
	}

}
