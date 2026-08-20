package com.studentos.project.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.studentos.project.dto.ProjectRequest;
import com.studentos.project.dto.ProjectResponse;
import com.studentos.project.entity.Project;
import com.studentos.project.repository.ProjectRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl
        implements ProjectService {

    private final ProjectRepository
            projectRepository;

    private final UserRepository
            userRepository;

    @Override
    public ProjectResponse addProject(
            String email,
            ProjectRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Project project =
                Project.builder()
                        .title(request.getTitle())
                        .description(
                                request.getDescription())
                        .techStack(
                                request.getTechStack())
                        .difficulty(
                                request.getDifficulty())
                        .status(
                                request.getStatus())
                        .githubLink(
                                request.getGithubLink())
                        .startDate(
                                request.getStartDate())
                        .completionDate(
                                request.getCompletionDate())
                        .user(user)
                        .build();

        Project savedProject =
                projectRepository
                        .save(project);

        return mapToResponse(
                savedProject);
    }

    @Override
    public List<ProjectResponse>
    getProjects(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        return projectRepository
                .findByUserId(
                        user.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(
                        Collectors.toList());
    }

    @Override
    public ProjectResponse updateProject(
            Long projectId,
            String email,
            ProjectRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found"));

        if (!project.getUser()
                .getId()
                .equals(
                        user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        project.setTitle(
                request.getTitle());

        project.setDescription(
                request.getDescription());

        project.setTechStack(
                request.getTechStack());

        project.setDifficulty(
                request.getDifficulty());

        project.setStatus(
                request.getStatus());

        project.setGithubLink(
                request.getGithubLink());

        project.setStartDate(
                request.getStartDate());

        project.setCompletionDate(
                request.getCompletionDate());

        return mapToResponse(
                projectRepository
                        .save(project));
    }

    @Override
    public void deleteProject(
            Long projectId,
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Project project =
                projectRepository
                        .findById(projectId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found"));

        if (!project.getUser()
                .getId()
                .equals(
                        user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        projectRepository
                .delete(project);
    }

    private ProjectResponse
    mapToResponse(
            Project project) {

        return ProjectResponse
                .builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(
                        project.getDescription())
                .techStack(
                        project.getTechStack())
                .difficulty(
                        project.getDifficulty())
                .status(
                        project.getStatus())
                .githubLink(
                        project.getGithubLink())
                .startDate(
                        project.getStartDate())
                .completionDate(
                        project.getCompletionDate())
                .build();
    }
}