package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erasmProject.dto.RoleDTO;
import com.erasmProject.service.RoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/roles")
public class RoleController {
	@Autowired
	private RoleService roleService;
	@PostMapping("/add")
	public RoleDTO addRole(@Valid@RequestBody RoleDTO roleDTO) { 
		return roleService.saveRole(roleDTO);
	}
	
	@GetMapping("/details/{id}")
    public RoleDTO getRole(@PathVariable("id") Integer id) {
        return roleService.getRoleById(id);
    }
	
	@GetMapping("/all")
    public List<RoleDTO> getAllRoles() {
        return roleService.getAllRoles();
    }
	@PutMapping("/update/{id}")
    public RoleDTO updateRole(@Valid@RequestBody RoleDTO roleDTO,
                              @PathVariable("id") Integer id) {
        return roleService.updateRole(id, roleDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteRole(@PathVariable("id") Integer id) {
        roleService.deleteRole(id);
    }

}
