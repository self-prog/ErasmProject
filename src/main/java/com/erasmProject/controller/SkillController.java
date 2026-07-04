package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erasmProject.dto.SkillDTO;
import com.erasmProject.service.SkillService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/skills")
public class SkillController {

    @Autowired
    private SkillService skillService;

    @PostMapping("/add")
    public SkillDTO addSkill(@Valid @RequestBody SkillDTO skillDTO) {
        return skillService.saveSkill(skillDTO);
    }

    @GetMapping("/details/{id}")
    public SkillDTO getSkill(@PathVariable("id") Integer id) {
        return skillService.getSkillById(id);
    }

    @GetMapping("/all")
    public List<SkillDTO> getAllSkills() {
        return skillService.getAllSkills();
    }

    @PutMapping("/update/{id}")
    public SkillDTO updateSkill(@Valid @RequestBody SkillDTO skillDTO,
                                @PathVariable("id") Integer id) {
        return skillService.updateSkill(id, skillDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteSkill(@PathVariable("id") Integer id) {
        skillService.deleteSkill(id);
    }

}