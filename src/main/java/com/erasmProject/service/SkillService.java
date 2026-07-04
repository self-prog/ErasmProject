package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.SkillDTO;

public interface SkillService {

    SkillDTO saveSkill(SkillDTO skillDTO);

    SkillDTO updateSkill(Integer skillId, SkillDTO skillDTO);

    void deleteSkill(Integer skillId);

    SkillDTO getSkillById(Integer skillId);

    List<SkillDTO> getAllSkills();

}