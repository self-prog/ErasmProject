package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.EmployeeDTO;
import com.erasmProject.dto.UserDTO;
import com.erasmProject.entity.Employee;
import com.erasmProject.entity.User;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.EmployeeMapper;
import com.erasmProject.mapper.UserMapper;
import com.erasmProject.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void testSaveEmployee() {

        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(1);

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setEmployeeId(1);
        employeeDTO.setName("Divya");
        employeeDTO.setAddress("Mysuru");
        employeeDTO.setPhoneNumber("9876543210");
        employeeDTO.setExperience(2);
        employeeDTO.setJoiningDate(LocalDate.now());
        employeeDTO.setEducation("MCA");
        employeeDTO.setUser(userDTO);

        Employee employee = new Employee();
        employee.setEmployeeId(1);
        employee.setName("Divya");

        when(employeeMapper.toEntity(employeeDTO))
                .thenReturn(employee);

        when(employeeRepository.save(employee))
                .thenReturn(employee);

        when(employeeMapper.toDTO(employee))
                .thenReturn(employeeDTO);

        EmployeeDTO result = employeeService.saveEmployee(employeeDTO);

        assertEquals(1, result.getEmployeeId());
        assertEquals("Divya", result.getName());

        verify(employeeRepository).save(employee);
    }

    @Test
    void testGetEmployeeById() {

        Employee employee = new Employee();
        employee.setEmployeeId(1);
        employee.setName("Divya");

        EmployeeDTO dto = new EmployeeDTO();
        dto.setEmployeeId(1);
        dto.setName("Divya");

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(employee));

        when(employeeMapper.toDTO(employee))
                .thenReturn(dto);

        EmployeeDTO result = employeeService.getEmployeeById(1);

        assertEquals(1, result.getEmployeeId());
        assertEquals("Divya", result.getName());
    }

    @Test
    void testGetEmployeeById_NotFound() {

        when(employeeRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(1));
    }

    @Test
    void testUpdateEmployee() {

        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(1);

        User user = new User();
        user.setUserId(1);

        Employee existingEmployee = new Employee();
        existingEmployee.setEmployeeId(1);

        EmployeeDTO employeeDTO = new EmployeeDTO();
        employeeDTO.setName("Updated Name");
        employeeDTO.setAddress("Bangalore");
        employeeDTO.setPhoneNumber("9999999999");
        employeeDTO.setExperience(5);
        employeeDTO.setJoiningDate(LocalDate.now());
        employeeDTO.setEducation("M.Tech");
        employeeDTO.setUser(userDTO);

        Employee updatedEmployee = new Employee();
        updatedEmployee.setEmployeeId(1);
        updatedEmployee.setName("Updated Name");

        EmployeeDTO updatedDTO = new EmployeeDTO();
        updatedDTO.setEmployeeId(1);
        updatedDTO.setName("Updated Name");

        when(employeeRepository.findById(1))
                .thenReturn(Optional.of(existingEmployee));

        when(userMapper.toEntity(userDTO))
                .thenReturn(user);

        when(employeeRepository.save(existingEmployee))
                .thenReturn(updatedEmployee);

        when(employeeMapper.toDTO(updatedEmployee))
                .thenReturn(updatedDTO);

        EmployeeDTO result = employeeService.updateEmployee(1, employeeDTO);

        assertEquals("Updated Name", result.getName());

        verify(employeeRepository).save(existingEmployee);
    }

    @Test
    void testUpdateEmployee_NotFound() {

        EmployeeDTO dto = new EmployeeDTO();

        when(employeeRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> employeeService.updateEmployee(1, dto));
    }

    @Test
    void testDeleteEmployee() {

        employeeService.deleteEmployee(1);

        verify(employeeRepository).deleteById(1);
    }

    @Test
    void testGetAllEmployees() {

        Employee emp1 = new Employee();
        emp1.setEmployeeId(1);
        emp1.setName("Divya");

        Employee emp2 = new Employee();
        emp2.setEmployeeId(2);
        emp2.setName("Rahul");

        EmployeeDTO dto1 = new EmployeeDTO();
        dto1.setEmployeeId(1);
        dto1.setName("Divya");

        EmployeeDTO dto2 = new EmployeeDTO();
        dto2.setEmployeeId(2);
        dto2.setName("Rahul");

        when(employeeRepository.findAll())
                .thenReturn(Arrays.asList(emp1, emp2));

        when(employeeMapper.toDTO(emp1))
                .thenReturn(dto1);

        when(employeeMapper.toDTO(emp2))
                .thenReturn(dto2);

        List<EmployeeDTO> result = employeeService.getAllEmployees();

        assertEquals(2, result.size());
        assertEquals("Divya", result.get(0).getName());
        assertEquals("Rahul", result.get(1).getName());

        verify(employeeRepository).findAll();
    }
}