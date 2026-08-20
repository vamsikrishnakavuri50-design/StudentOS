package com.studentos.skill.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillResponse {

    private Long id;

    private String skillName;

    private String skillLevel;

    private Integer progress;

    private Boolean completed;
}