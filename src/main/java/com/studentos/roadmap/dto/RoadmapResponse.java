package com.studentos.roadmap.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoadmapResponse {

    private Long id;

    private String skillName;

    private Integer sequenceOrder;

    private Boolean completed;
}