package com.erasmProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.erasmProject.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

}