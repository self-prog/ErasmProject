package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.EmployeeSkillDTO;
import com.erasmProject.entity.EmployeeSkill;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.EmployeeSkillMapper;
import com.erasmProject.repository.EmployeeSkillRepository;
import com.erasmProject.service.EmployeeSkillService;

@Service
public class EmployeeSkillServiceImpl implements EmployeeSkillService {
	private static final Logger logger =
	        LoggerFactory.getLogger(EmployeeSkillServiceImpl.class);

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    @Autowired
    private EmployeeSkillMapper employeeSkillMapper;

    @Override
    public EmployeeSkillDTO saveEmployeeSkill(EmployeeSkillDTO employeeSkillDTO) {
    	logger.info("Adding skill to employee.");

        EmployeeSkill employeeSkill = employeeSkillMapper.toEntity(employeeSkillDTO);
        EmployeeSkill savedEmployeeSkill = employeeSkillRepository.save(employeeSkill);
        logger.info("Employee skill added successfully.");

        return employeeSkillMapper.toDTO(savedEmployeeSkill);
    }

    @Override
    public EmployeeSkillDTO updateEmployeeSkill(Integer employeeSkillId,
            EmployeeSkillDTO employeeSkillDTO) {
    	logger.info("Updating employee skill with ID: {}", employeeSkillId);

        EmployeeSkill employeeSkill = employeeSkillRepository.findById(employeeSkillId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee Skill not found with id : " + employeeSkillId));

        employeeSkill.setEmployee(employeeSkillMapper.toEntity(employeeSkillDTO).getEmployee());
        employeeSkill.setSkill(employeeSkillMapper.toEntity(employeeSkillDTO).getSkill());
        employeeSkill.setSkillLevel(employeeSkillDTO.getSkillLevel());
        employeeSkill.setExperience(employeeSkillDTO.getExperience());

        EmployeeSkill updatedEmployeeSkill = employeeSkillRepository.save(employeeSkill);
        logger.info("Employee skill updated successfully.");

        return employeeSkillMapper.toDTO(updatedEmployeeSkill);
    }

    @Override
    public void deleteEmployeeSkill(Integer employeeSkillId) {
    	logger.info("Deleting employee skill with ID: {}", employeeSkillId);

        employeeSkillRepository.deleteById(employeeSkillId);
        logger.info("Employee skill deleted successfully.");

    }

    @Override
    public EmployeeSkillDTO getEmployeeSkillById(Integer employeeSkillId) {
    	logger.info("Fetching employee skill with ID: {}", employeeSkillId);

        EmployeeSkill employeeSkill = employeeSkillRepository.findById(employeeSkillId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee Skill not found with id : " + employeeSkillId));

        return employeeSkillMapper.toDTO(employeeSkill);
    }

    @Override
    public List<EmployeeSkillDTO> getAllEmployeeSkills() {
    logger.info("Fetching all employee skills.");

        List<EmployeeSkill> employeeSkillList = employeeSkillRepository.findAll();

        List<EmployeeSkillDTO> employeeSkillDTOList = employeeSkillList.stream()
                .map(employeeSkill -> employeeSkillMapper.toDTO(employeeSkill))
                .collect(Collectors.toList());

        return employeeSkillDTOList;
    }

}