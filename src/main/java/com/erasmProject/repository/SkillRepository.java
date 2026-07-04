package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Integer> {
	boolean existsBySkillName(String skillName);

}