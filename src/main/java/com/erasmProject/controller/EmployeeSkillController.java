package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.EmployeeSkillDTO;
import com.erasmProject.service.EmployeeSkillService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee-skills")
public class EmployeeSkillController {

    @Autowired
    private EmployeeSkillService employeeSkillService;

    @PostMapping("/add")
    public EmployeeSkillDTO addEmployeeSkill(
            @Valid @RequestBody EmployeeSkillDTO employeeSkillDTO) {

        return employeeSkillService.saveEmployeeSkill(employeeSkillDTO);
    }

    @GetMapping("/details/{id}")
    public EmployeeSkillDTO getEmployeeSkill(@PathVariable("id") Integer id) {

        return employeeSkillService.getEmployeeSkillById(id);
    }

    @GetMapping("/all")
    public List<EmployeeSkillDTO> getAllEmployeeSkills() {

        return employeeSkillService.getAllEmployeeSkills();
    }

    @PutMapping("/update/{id}")
    public EmployeeSkillDTO updateEmployeeSkill(
            @Valid @RequestBody EmployeeSkillDTO employeeSkillDTO,
            @PathVariable("id") Integer id) {

        return employeeSkillService.updateEmployeeSkill(id, employeeSkillDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployeeSkill(@PathVariable("id") Integer id) {

        employeeSkillService.deleteEmployeeSkill(id);
    }

}