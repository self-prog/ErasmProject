package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.entity.Project;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.ProjectMapper;
import com.erasmProject.repository.ProjectRepository;
import com.erasmProject.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {
	private static final Logger logger =
	        LoggerFactory.getLogger(ProjectServiceImpl.class);

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ProjectMapper projectMapper;

    @Override
    public ProjectDTO saveProject(ProjectDTO projectDTO) {
    	logger.info("Creating new project: {}", projectDTO.getProjectName());

        Project project = projectMapper.toEntity(projectDTO);
        Project savedProject = projectRepository.save(project);
        logger.info("Project created successfully.");

        return projectMapper.toDTO(savedProject);
    }

    @Override
    public ProjectDTO updateProject(Integer projectId, ProjectDTO projectDTO) {
    	logger.info("Updating project with ID: {}", projectId);

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id : " + projectId));

        project.setProjectName(projectDTO.getProjectName());
        project.setClientName(projectDTO.getClientName());
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());
        project.setTechnologyStack(projectDTO.getTechnologyStack());
        project.setBudget(projectDTO.getBudget());

        Project updatedProject = projectRepository.save(project);
        logger.info("Project updated successfully.");

        return projectMapper.toDTO(updatedProject);
    }

    @Override
    public void deleteProject(Integer projectId) {
    	logger.info("Deleting project with ID: {}", projectId);

        projectRepository.deleteById(projectId);
        logger.info("Project deleted successfully.");

    }

    @Override
    public ProjectDTO getProjectById(Integer projectId) {
    	logger.info("Fetching project with ID: {}", projectId);

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id : " + projectId));

        return projectMapper.toDTO(project);
    }

    @Override
    public List<ProjectDTO> getAllProjects() {
    	logger.info("Fetching all projects.");

        List<Project> projectList = projectRepository.findAll();

        List<ProjectDTO> projectDTOList = projectList.stream()
                .map(project -> projectMapper.toDTO(project))
                .collect(Collectors.toList());

        return projectDTOList;
    }

}