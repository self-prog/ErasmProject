package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.SkillDTO;
import com.erasmProject.entity.Skill;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.SkillMapper;
import com.erasmProject.repository.SkillRepository;
import com.erasmProject.service.SkillService;

@Service
public class SkillServiceImpl implements SkillService {
	private static final Logger logger =
	        LoggerFactory.getLogger(SkillServiceImpl.class);
	@Autowired
    private SkillRepository skillRepository;

    @Autowired
    private SkillMapper skillMapper;

    @Override
    public SkillDTO saveSkill(SkillDTO skillDTO) {
     	logger.info("Creating new skill: {}", skillDTO.getSkillName());
     	if (skillRepository.existsBySkillName(skillDTO.getSkillName())) {
            throw new DuplicateResourceException("Skill already exists.");
        }

        Skill skill = skillMapper.toEntity(skillDTO);
        Skill savedSkill = skillRepository.save(skill);
        logger.info("Skill created successfully.");

        return skillMapper.toDTO(savedSkill);
    }

    @Override
    public SkillDTO updateSkill(Integer skillId, SkillDTO skillDTO) {
    	logger.info("Updating skill with ID: {}", skillId);

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                new ResourceNotFoundException("Skill not found with id : " + skillId));

        skill.setSkillName(skillDTO.getSkillName());
        skill.setDescription(skillDTO.getDescription());

        Skill updatedSkill = skillRepository.save(skill);
        logger.info("Skill updated successfully.");

        return skillMapper.toDTO(updatedSkill);
    }

    @Override
    public void deleteSkill(Integer skillId) {
    	logger.info("Deleting skill with ID: {}", skillId);
        skillRepository.deleteById(skillId);
        logger.info("Skill deleted successfully.");

    }

    @Override
    public SkillDTO getSkillById(Integer skillId) {
    	logger.info("Fetching skill with ID: {}", skillId);

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() ->
                new ResourceNotFoundException("Skill not found with id : " + skillId));

        return skillMapper.toDTO(skill);
    }

    @Override
    public List<SkillDTO> getAllSkills() {
    	logger.info("Fetching all skills.");

        List<Skill> skillList = skillRepository.findAll();

        List<SkillDTO> skillDTOList = skillList.stream()
                .map(skill -> skillMapper.toDTO(skill))
                .collect(Collectors.toList());

        return skillDTOList;
    }

}
