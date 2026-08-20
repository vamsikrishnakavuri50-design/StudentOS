package com.studentos.skill.dto;

import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillRequest {

    @NotBlank(
            message =
            "Skill name is required")
    private String skillName;

    @NotBlank(
            message =
            "Skill level is required")
    private String skillLevel;

    @NotNull(
            message =
            "Progress is required")
    @Min(
            value = 0,
            message =
            "Progress cannot be less than 0")
    @Max(
            value = 100,
            message =
            "Progress cannot exceed 100")
    private Integer progress;
}