package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.EmployeeDTO;

public interface EmployeeService {
	EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);
	EmployeeDTO updateEmployee(Integer employeeId, EmployeeDTO employeeDTO);
	void deleteEmployee(Integer employeeId);
	EmployeeDTO getEmployeeById(Integer employeeId);
	List<EmployeeDTO> getAllEmployees();

}
