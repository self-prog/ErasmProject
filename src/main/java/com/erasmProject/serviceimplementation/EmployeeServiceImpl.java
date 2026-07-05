package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.EmployeeDTO;
import com.erasmProject.entity.Employee;
import com.erasmProject.entity.User;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.EmployeeMapper;
import com.erasmProject.mapper.UserMapper;
import com.erasmProject.repository.EmployeeRepository;
import com.erasmProject.repository.UserRepository;
import com.erasmProject.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	private static final Logger logger =
	        LoggerFactory.getLogger(EmployeeServiceImpl.class);
	@Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserRepository userRepository;

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {

        logger.info("Creating new employee: {}", employeeDTO.getName());

        Employee employee = new Employee();

        employee.setName(employeeDTO.getName());
        employee.setAddress(employeeDTO.getAddress());
        employee.setPhoneNumber(employeeDTO.getPhoneNumber());
        employee.setExperience(employeeDTO.getExperience());
        employee.setJoiningDate(employeeDTO.getJoiningDate());
        employee.setEducation(employeeDTO.getEducation());

        User user = userRepository.findById(employeeDTO.getUser().getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        employee.setUser(user);

        Employee savedEmployee = employeeRepository.save(employee);

        logger.info("Employee created successfully.");

        return employeeMapper.toDTO(savedEmployee);
    }
	

	@Override
	public EmployeeDTO updateEmployee(Integer employeeId, EmployeeDTO employeeDTO) {
		logger.info("Updating employee with ID: {}", employeeId);
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + employeeId));
	    employee.setName(employeeDTO.getName());
	    employee.setAddress(employeeDTO.getAddress());
	    employee.setPhoneNumber(employeeDTO.getPhoneNumber());
	    employee.setExperience(employeeDTO.getExperience());
	    employee.setJoiningDate(employeeDTO.getJoiningDate());
	    employee.setEducation(employeeDTO.getEducation());
	    User user = userRepository.findById(employeeDTO.getUser().getUserId())
	            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    employee.setUser(user);
	    Employee updatedEmployee = employeeRepository.save(employee);
	    logger.info("Employee updated successfully.");
	    return employeeMapper.toDTO(updatedEmployee);
	}

	@Override
	public void deleteEmployee(Integer employeeId) {
		logger.info("Deleting employee with ID: {}", employeeId);
		employeeRepository.deleteById(employeeId);
		logger.info("Employee deleted successfully.");
		
		
	}

	@Override
	public EmployeeDTO getEmployeeById(Integer employeeId) {
		logger.info("Fetching employee with ID: {}", employeeId);
		Employee employee = employeeRepository.findById(employeeId)
		        .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : " + employeeId));
	    return employeeMapper.toDTO(employee);
	}

	@Override
	public List<EmployeeDTO> getAllEmployees() {
		logger.info("Fetching all employees.");
		 List<Employee> employeeList = employeeRepository.findAll();
		    List<EmployeeDTO> employeeDTOList = employeeList.stream()
		            .map(employee -> employeeMapper.toDTO(employee))
		            .collect(Collectors.toList());
		    return employeeDTOList;
	}

}
