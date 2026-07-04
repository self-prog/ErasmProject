package com.erasmProject.mapper;

import org.springframework.stereotype.Component;

import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.entity.Project;

@Component
public class ProjectMapper {

    public ProjectDTO toDTO(Project project) {

        if (project == null) {
            return null;
        }

        ProjectDTO dto = new ProjectDTO();

        dto.setProjectId(project.getProjectId());
        dto.setProjectName(project.getProjectName());
        dto.setClientName(project.getClientName());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setTechnologyStack(project.getTechnologyStack());
        dto.setBudget(project.getBudget());

        return dto;
    }

    public Project toEntity(ProjectDTO dto) {

        if (dto == null) {
            return null;
        }

        Project project = new Project();

        project.setProjectId(dto.getProjectId());
        project.setProjectName(dto.getProjectName());
        project.setClientName(dto.getClientName());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setTechnologyStack(dto.getTechnologyStack());
        project.setBudget(dto.getBudget());

        return project;
    }
}