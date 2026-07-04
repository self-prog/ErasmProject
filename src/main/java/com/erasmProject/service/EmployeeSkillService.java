package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.EmployeeSkillDTO;

public interface EmployeeSkillService {

    EmployeeSkillDTO saveEmployeeSkill(EmployeeSkillDTO employeeSkillDTO);

    EmployeeSkillDTO updateEmployeeSkill(Integer employeeSkillId, EmployeeSkillDTO employeeSkillDTO);

    void deleteEmployeeSkill(Integer employeeSkillId);

    EmployeeSkillDTO getEmployeeSkillById(Integer employeeSkillId);

    List<EmployeeSkillDTO> getAllEmployeeSkills();

}