package com.erasmProject.dto;

import jakarta.validation.constraints.NotBlank;

public class RoleDTO {
	private Integer roleId;
	@NotBlank(message = "Role name is required")
	private String roleName;
	public RoleDTO() {
		
	}
	public Integer getRoleId() {
		return roleId;
	}
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	

}
