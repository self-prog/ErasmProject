package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.SkillDTO;
import com.erasmProject.entity.Skill;
import com.erasmProject.exception.DuplicateResourceException;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.SkillMapper;
import com.erasmProject.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
public class SkillServiceImplTest {

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private SkillMapper skillMapper;

    @InjectMocks
    private SkillServiceImpl skillService;

    @Test
    void testSaveSkill() {

        SkillDTO skillDTO = new SkillDTO();
        skillDTO.setSkillId(1);
        skillDTO.setSkillName("Java");
        skillDTO.setDescription("Programming Language");

        Skill skill = new Skill();
        skill.setSkillId(1);
        skill.setSkillName("Java");
        skill.setDescription("Programming Language");

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(false);

        when(skillMapper.toEntity(skillDTO))
                .thenReturn(skill);

        when(skillRepository.save(skill))
                .thenReturn(skill);

        when(skillMapper.toDTO(skill))
                .thenReturn(skillDTO);

        SkillDTO result = skillService.saveSkill(skillDTO);

        assertEquals(1, result.getSkillId());
        assertEquals("Java", result.getSkillName());

        verify(skillRepository).save(skill);
    }

    @Test
    void testSaveSkill_DuplicateSkill() {

        SkillDTO skillDTO = new SkillDTO();
        skillDTO.setSkillName("Java");

        when(skillRepository.existsBySkillName("Java"))
                .thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> skillService.saveSkill(skillDTO));

        verify(skillRepository).existsBySkillName("Java");
    }

    @Test
    void testGetSkillById() {

        Skill skill = new Skill();
        skill.setSkillId(1);
        skill.setSkillName("Java");
        skill.setDescription("Programming");

        SkillDTO dto = new SkillDTO();
        dto.setSkillId(1);
        dto.setSkillName("Java");
        dto.setDescription("Programming");

        when(skillRepository.findById(1))
                .thenReturn(Optional.of(skill));

        when(skillMapper.toDTO(skill))
                .thenReturn(dto);

        SkillDTO result = skillService.getSkillById(1);

        assertEquals(1, result.getSkillId());
        assertEquals("Java", result.getSkillName());
    }

    @Test
    void testGetSkillById_NotFound() {

        when(skillRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> skillService.getSkillById(1));
    }

    @Test
    void testUpdateSkill() {

        Skill existingSkill = new Skill();
        existingSkill.setSkillId(1);
        existingSkill.setSkillName("Core Java");
        existingSkill.setDescription("Old Description");

        SkillDTO skillDTO = new SkillDTO();
        skillDTO.setSkillId(1);
        skillDTO.setSkillName("Advanced Java");
        skillDTO.setDescription("Updated Description");

        Skill updatedSkill = new Skill();
        updatedSkill.setSkillId(1);
        updatedSkill.setSkillName("Advanced Java");
        updatedSkill.setDescription("Updated Description");

        SkillDTO updatedDTO = new SkillDTO();
        updatedDTO.setSkillId(1);
        updatedDTO.setSkillName("Advanced Java");
        updatedDTO.setDescription("Updated Description");

        when(skillRepository.findById(1))
                .thenReturn(Optional.of(existingSkill));

        when(skillRepository.save(existingSkill))
                .thenReturn(updatedSkill);

        when(skillMapper.toDTO(updatedSkill))
                .thenReturn(updatedDTO);

        SkillDTO result = skillService.updateSkill(1, skillDTO);

        assertEquals("Advanced Java", result.getSkillName());
        assertEquals("Updated Description", result.getDescription());

        verify(skillRepository).save(existingSkill);
    }

    @Test
    void testUpdateSkill_NotFound() {

        SkillDTO skillDTO = new SkillDTO();

        when(skillRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> skillService.updateSkill(1, skillDTO));
    }

    @Test
    void testDeleteSkill() {

        skillService.deleteSkill(1);

        verify(skillRepository).deleteById(1);
    }

    @Test
    void testGetAllSkills() {

        Skill skill1 = new Skill();
        skill1.setSkillId(1);
        skill1.setSkillName("Java");
        skill1.setDescription("Programming");

        Skill skill2 = new Skill();
        skill2.setSkillId(2);
        skill2.setSkillName("Spring Boot");
        skill2.setDescription("Framework");

        SkillDTO dto1 = new SkillDTO();
        dto1.setSkillId(1);
        dto1.setSkillName("Java");
        dto1.setDescription("Programming");

        SkillDTO dto2 = new SkillDTO();
        dto2.setSkillId(2);
        dto2.setSkillName("Spring Boot");
        dto2.setDescription("Framework");

        when(skillRepository.findAll())
                .thenReturn(Arrays.asList(skill1, skill2));

        when(skillMapper.toDTO(skill1))
                .thenReturn(dto1);

        when(skillMapper.toDTO(skill2))
                .thenReturn(dto2);

        List<SkillDTO> result = skillService.getAllSkills();

        assertEquals(2, result.size());
        assertEquals("Java", result.get(0).getSkillName());
        assertEquals("Spring Boot", result.get(1).getSkillName());

        verify(skillRepository).findAll();
    }
}