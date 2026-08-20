package com.studentos.analytics.dto;

import lombok.Builder;
import lombok.Data;




@Data
@Builder
public class AnalyticsResponse {

    private Integer overallProgress;

    private Integer roadmapProgress;

    private Integer projectCompletionRate;

    private Long completedSkills;

    private Long remainingSkills;

    private Long completedRoadmaps;

    private Long remainingRoadmaps;

    private String strongestArea;

    private String nextFocusArea;
    
   
}