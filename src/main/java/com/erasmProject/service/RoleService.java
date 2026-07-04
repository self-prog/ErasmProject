package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.RoleDTO;

public interface RoleService {
	 RoleDTO saveRole(RoleDTO roleDTO);
	 RoleDTO updateRole(Integer roleId, RoleDTO roleDTO);
     void deleteRole(Integer roleId);
     RoleDTO getRoleById(Integer roleId);
     List<RoleDTO> getAllRoles();

}
