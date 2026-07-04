package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.ProjectDTO;

public interface ProjectService {

    ProjectDTO saveProject(ProjectDTO projectDTO);

    ProjectDTO updateProject(Integer projectId, ProjectDTO projectDTO);

    void deleteProject(Integer projectId);

    ProjectDTO getProjectById(Integer projectId);

    List<ProjectDTO> getAllProjects();

}