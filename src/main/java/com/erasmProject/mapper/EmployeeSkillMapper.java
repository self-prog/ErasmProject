package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.EmployeeSkillDTO;
import com.erasmProject.entity.EmployeeSkill;

@Component
public class EmployeeSkillMapper {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private SkillMapper skillMapper;

    public EmployeeSkillDTO toDTO(EmployeeSkill employeeSkill) {

        if (employeeSkill == null)
            return null;

        EmployeeSkillDTO dto = new EmployeeSkillDTO();

        dto.setEmployeeSkillId(employeeSkill.getEmployeeSkillId());
        dto.setEmployee(employeeMapper.toDTO(employeeSkill.getEmployee()));
        dto.setSkill(skillMapper.toDTO(employeeSkill.getSkill()));
        dto.setSkillLevel(employeeSkill.getSkillLevel());
        dto.setExperience(employeeSkill.getExperience());

        return dto;
    }

    public EmployeeSkill toEntity(EmployeeSkillDTO dto) {

        if (dto == null)
            return null;

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployeeSkillId(dto.getEmployeeSkillId());
        employeeSkill.setEmployee(employeeMapper.toEntity(dto.getEmployee()));
        employeeSkill.setSkill(skillMapper.toEntity(dto.getSkill()));
        employeeSkill.setSkillLevel(dto.getSkillLevel());
        employeeSkill.setExperience(dto.getExperience());

        return employeeSkill;
    }

}