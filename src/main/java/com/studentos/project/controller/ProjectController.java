package com.studentos.project.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.studentos.project.dto.ProjectRequest;
import com.studentos.project.dto.ProjectResponse;
import com.studentos.project.service.ProjectService;

import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@SecurityRequirement(
        name = "bearerAuth")
public class ProjectController {

    private final ProjectService
            projectService;

    @PostMapping
    public ProjectResponse
    addProject(
            Principal principal,
            @RequestBody
            ProjectRequest request) {

        return projectService
                .addProject(
                        principal.getName(),
                        request);
    }

    @GetMapping
    public List<ProjectResponse>
    getProjects(
            Principal principal) {

        return projectService
                .getProjects(
                        principal.getName());
    }

    @PutMapping("/{projectId}")
    public ProjectResponse
    updateProject(
            @PathVariable
            Long projectId,
            Principal principal,
            @RequestBody
            ProjectRequest request) {

        return projectService
                .updateProject(
                        projectId,
                        principal.getName(),
                        request);
    }

    @DeleteMapping("/{projectId}")
    public String
    deleteProject(
            @PathVariable
            Long projectId,
            Principal principal) {

        projectService
                .deleteProject(
                        projectId,
                        principal.getName());

        return
                "Project deleted successfully";
    }
}