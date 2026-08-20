package com.studentos.project.service;

import java.util.List;

import com.studentos.project.dto.ProjectRequest;
import com.studentos.project.dto.ProjectResponse;

public interface ProjectService {

    ProjectResponse addProject(
            String email,
            ProjectRequest request);

    List<ProjectResponse> getProjects(
            String email);

    ProjectResponse updateProject(
            Long projectId,
            String email,
            ProjectRequest request);

    void deleteProject(
            Long projectId,
            String email);
}