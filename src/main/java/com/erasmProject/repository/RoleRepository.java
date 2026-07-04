package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasmProject.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {
	boolean existsByRoleName(String roleName);

}
