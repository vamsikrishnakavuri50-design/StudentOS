package com.studentos.roadmap.dto;

import jakarta.validation.constraints.*;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoadmapRequest {

    @NotBlank(
            message =
            "Skill name is required")
    private String skillName;

    @NotNull(
            message =
            "Sequence order is required")
    @Min(
            value = 1,
            message =
            "Sequence order must be at least 1")
    private Integer sequenceOrder;

    private Boolean completed;
}