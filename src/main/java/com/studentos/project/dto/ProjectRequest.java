package com.studentos.project.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectRequest {

    @NotBlank(
            message =
            "Title is required")
    private String title;

    @NotBlank(
            message =
            "Description is required")
    private String description;

    @NotBlank(
            message =
            "Tech stack is required")
    private String techStack;

    @NotBlank(
            message =
            "Difficulty is required")
    private String difficulty;

    @NotBlank(
            message =
            "Status is required")
    private String status;

    private String githubLink;

    private LocalDate startDate;

    private LocalDate completionDate;
}