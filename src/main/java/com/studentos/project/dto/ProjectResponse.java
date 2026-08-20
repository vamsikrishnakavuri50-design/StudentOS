package com.studentos.project.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {

    private Long id;

    private String title;

    private String description;

    private String techStack;

    private String difficulty;

    private String status;

    private String githubLink;

    private LocalDate startDate;

    private LocalDate completionDate;
}