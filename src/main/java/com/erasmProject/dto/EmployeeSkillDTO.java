package com.erasmProject.dto;

import com.erasmProject.enums.SkillLevel;

public class EmployeeSkillDTO {

    private Integer employeeSkillId;
    private EmployeeDTO employee;
    private SkillDTO skill;
    private SkillLevel skillLevel;
    private Integer experience;

    public EmployeeSkillDTO() {
    }

    public Integer getEmployeeSkillId() {
        return employeeSkillId;
    }

    public void setEmployeeSkillId(Integer employeeSkillId) {
        this.employeeSkillId = employeeSkillId;
    }

    public EmployeeDTO getEmployee() {
        return employee;
    }

    public void setEmployee(EmployeeDTO employee) {
        this.employee = employee;
    }

    public SkillDTO getSkill() {
        return skill;
    }

    public void setSkill(SkillDTO skill) {
        this.skill = skill;
    }

    

    public SkillLevel getSkillLevel() {
		return skillLevel;
	}

	public void setSkillLevel(SkillLevel skillLevel) {
		this.skillLevel = skillLevel;
	}

	public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }
}