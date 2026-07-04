package com.erasmProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping("/add")
    public ProjectDTO addProject(@Valid @RequestBody ProjectDTO projectDTO) {
        return projectService.saveProject(projectDTO);
    }

    @GetMapping("/details/{id}")
    public ProjectDTO getProject(@PathVariable("id") Integer id) {
        return projectService.getProjectById(id);
    }

    @GetMapping("/all")
    public List<ProjectDTO> getAllProjects() {
        return projectService.getAllProjects();
    }

    @PutMapping("/update/{id}")
    public ProjectDTO updateProject(@Valid @RequestBody ProjectDTO projectDTO,
                                    @PathVariable("id") Integer id) {
        return projectService.updateProject(id, projectDTO);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProject(@PathVariable("id") Integer id) {
        projectService.deleteProject(id);
    }

}