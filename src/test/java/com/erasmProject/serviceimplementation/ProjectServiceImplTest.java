package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.entity.Project;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.ProjectMapper;
import com.erasmProject.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceImplTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private ProjectMapper projectMapper;

    @InjectMocks
    private ProjectServiceImpl projectService;

    @Test
    void testSaveProject() {

        ProjectDTO dto = new ProjectDTO();
        dto.setProjectId(1);
        dto.setProjectName("ERASM");
        dto.setClientName("ABC");
        dto.setStartDate(LocalDate.now());
        dto.setEndDate(LocalDate.now().plusMonths(6));
        dto.setTechnologyStack("Spring Boot");
        dto.setBudget(500000.0);

        Project project = new Project();
        project.setProjectId(1);
        project.setProjectName("ERASM");

        when(projectMapper.toEntity(dto)).thenReturn(project);
        when(projectRepository.save(project)).thenReturn(project);
        when(projectMapper.toDTO(project)).thenReturn(dto);

        ProjectDTO result = projectService.saveProject(dto);

        assertEquals(1, result.getProjectId());
        assertEquals("ERASM", result.getProjectName());

        verify(projectRepository).save(project);
    }

    @Test
    void testGetProjectById() {

        Project project = new Project();
        project.setProjectId(1);
        project.setProjectName("ERASM");

        ProjectDTO dto = new ProjectDTO();
        dto.setProjectId(1);
        dto.setProjectName("ERASM");

        when(projectRepository.findById(1))
                .thenReturn(Optional.of(project));

        when(projectMapper.toDTO(project))
                .thenReturn(dto);

        ProjectDTO result = projectService.getProjectById(1);

        assertEquals(1, result.getProjectId());
        assertEquals("ERASM", result.getProjectName());
    }

    @Test
    void testGetProjectById_NotFound() {

        when(projectRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> projectService.getProjectById(1));
    }

    @Test
    void testUpdateProject() {

        Project existing = new Project();
        existing.setProjectId(1);

        ProjectDTO dto = new ProjectDTO();
        dto.setProjectName("Updated Project");
        dto.setClientName("XYZ");
        dto.setStartDate(LocalDate.now());
        dto.setEndDate(LocalDate.now().plusMonths(3));
        dto.setTechnologyStack("Java");
        dto.setBudget(1000000.0);

        Project updated = new Project();
        updated.setProjectId(1);
        updated.setProjectName("Updated Project");

        ProjectDTO updatedDTO = new ProjectDTO();
        updatedDTO.setProjectId(1);
        updatedDTO.setProjectName("Updated Project");

        when(projectRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(projectRepository.save(existing))
                .thenReturn(updated);

        when(projectMapper.toDTO(updated))
                .thenReturn(updatedDTO);

        ProjectDTO result = projectService.updateProject(1, dto);

        assertEquals("Updated Project", result.getProjectName());

        verify(projectRepository).save(existing);
    }

    @Test
    void testUpdateProject_NotFound() {

        ProjectDTO dto = new ProjectDTO();

        when(projectRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> projectService.updateProject(1, dto));
    }

    @Test
    void testDeleteProject() {

        projectService.deleteProject(1);

        verify(projectRepository).deleteById(1);
    }

    @Test
    void testGetAllProjects() {

        Project p1 = new Project();
        p1.setProjectId(1);
        p1.setProjectName("Project A");

        Project p2 = new Project();
        p2.setProjectId(2);
        p2.setProjectName("Project B");

        ProjectDTO d1 = new ProjectDTO();
        d1.setProjectId(1);
        d1.setProjectName("Project A");

        ProjectDTO d2 = new ProjectDTO();
        d2.setProjectId(2);
        d2.setProjectName("Project B");

        when(projectRepository.findAll())
                .thenReturn(Arrays.asList(p1, p2));

        when(projectMapper.toDTO(p1)).thenReturn(d1);
        when(projectMapper.toDTO(p2)).thenReturn(d2);

        List<ProjectDTO> result = projectService.getAllProjects();

        assertEquals(2, result.size());
        assertEquals("Project A", result.get(0).getProjectName());
        assertEquals("Project B", result.get(1).getProjectName());

        verify(projectRepository).findAll();
    }
}