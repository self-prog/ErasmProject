package com.erasmProject.mapper;

import org.springframework.stereotype.Component;

import com.erasmProject.dto.RoleDTO;
import com.erasmProject.entity.Role;
@Component
public class RoleMapper {
	public RoleDTO toDTO(Role role) {
		 if (role == null) {
		        return null;
		    }
		RoleDTO roleDTO = new RoleDTO();
		roleDTO.setRoleId(role.getRoleId());
		roleDTO.setRoleName(role.getRoleName());
		return roleDTO;

	}

	public Role toEntity(RoleDTO roleDTO) {
		if (roleDTO == null) {
	        return null;
	    }
		Role role = new Role();
		role.setRoleId(roleDTO.getRoleId());
		role.setRoleName(roleDTO.getRoleName());
		return role;

	}

}
