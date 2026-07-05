package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.EmployeeDTO;
import com.erasmProject.entity.Employee;
@Component
public class EmployeeMapper {

    @Autowired
    private UserMapper userMapper;
	public EmployeeDTO toDTO(Employee employee) {
	    EmployeeDTO employeeDTO = new EmployeeDTO();

	    employeeDTO.setEmployeeId(employee.getEmployeeId());
	    employeeDTO.setName(employee.getName());
	    employeeDTO.setAddress(employee.getAddress());
	    employeeDTO.setPhoneNumber(employee.getPhoneNumber());
	    employeeDTO.setExperience(employee.getExperience());
	    employeeDTO.setJoiningDate(employee.getJoiningDate());
	    employeeDTO.setEducation(employee.getEducation());

	    employeeDTO.setUser(userMapper.toDTO(employee.getUser()));

	    return employeeDTO;
	}
	public Employee toEntity(EmployeeDTO employeeDTO) {
	    Employee employee = new Employee();

	    employee.setEmployeeId(employeeDTO.getEmployeeId());
	    employee.setName(employeeDTO.getName());
	    employee.setAddress(employeeDTO.getAddress());
	    employee.setPhoneNumber(employeeDTO.getPhoneNumber());
	    employee.setExperience(employeeDTO.getExperience());
	    employee.setJoiningDate(employeeDTO.getJoiningDate());
	    employee.setEducation(employeeDTO.getEducation());

	    employee.setUser(userMapper.toEntity(employeeDTO.getUser()));

	    return employee;
	}

}
