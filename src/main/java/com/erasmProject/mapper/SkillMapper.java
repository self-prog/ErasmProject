package com.erasmProject.mapper;

import org.springframework.stereotype.Component;

import com.erasmProject.dto.SkillDTO;
import com.erasmProject.entity.Skill;

@Component
public class SkillMapper {

    public SkillDTO toDTO(Skill skill) {

        if (skill == null) {
            return null;
        }

        SkillDTO dto = new SkillDTO();

        dto.setSkillId(skill.getSkillId());
        dto.setSkillName(skill.getSkillName());
        dto.setDescription(skill.getDescription());

        return dto;
    }

    public Skill toEntity(SkillDTO dto) {

        if (dto == null) {
            return null;
        }

        Skill skill = new Skill();

        skill.setSkillId(dto.getSkillId());
        skill.setSkillName(dto.getSkillName());
        skill.setDescription(dto.getDescription());

        return skill;
    }
}