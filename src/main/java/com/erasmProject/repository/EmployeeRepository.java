package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasmProject.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
