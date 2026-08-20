package com.studentos.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

	private String fullName;
	private String degreeName;
	private String semester;
	private String dreamRole;

	private Integer totalSkills;

	private Integer beginnerSkills;
	private Integer intermediateSkills;
	private Integer advancedSkills;

	private Integer completedProjects;
	private Integer ongoingProjects;

	private Integer roadmapProgress;

	private String recommendedSkill;
}