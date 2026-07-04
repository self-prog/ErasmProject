package com.erasmProject.dto;

import jakarta.validation.constraints.NotBlank;

public class SkillDTO {

    private Integer skillId;

    @NotBlank(message = "Skill name is required")
    private String skillName;

    private String description;

    public SkillDTO() {
    }

    public Integer getSkillId() {
        return skillId;
    }

    public void setSkillId(Integer skillId) {
        this.skillId = skillId;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}