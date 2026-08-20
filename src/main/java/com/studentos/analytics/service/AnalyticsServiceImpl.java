package com.studentos.analytics.service;

import org.springframework.stereotype.Service;

import com.studentos.analytics.dto.AnalyticsResponse;
import com.studentos.project.repository.ProjectRepository;
import com.studentos.roadmap.entity.Roadmap;
import com.studentos.roadmap.repository.RoadmapRepository;
import com.studentos.skill.repository.SkillRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl
        implements AnalyticsService {

    private final UserRepository
            userRepository;

    private final SkillRepository
            skillRepository;

    private final ProjectRepository
            projectRepository;

    private final RoadmapRepository
            roadmapRepository;

    @Override
    public AnalyticsResponse
    getAnalytics(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Long userId =
                user.getId();

        /*
         * Skills Statistics
         */

        long totalSkills =
                skillRepository
                        .countByUserId(
                                userId);

        long completedSkills =
                skillRepository
                        .countByUserIdAndCompleted(
                                userId,
                                true);

        long remainingSkills =
                totalSkills
                        - completedSkills;

        /*
         * Roadmap Statistics
         */

        long totalRoadmaps =
                roadmapRepository
                        .countByUserId(
                                userId);

        long completedRoadmaps =
                roadmapRepository
                        .countByUserIdAndCompleted(
                                userId,
                                true);

        long remainingRoadmaps =
                totalRoadmaps
                        - completedRoadmaps;

        /*
         * Project Statistics
         */

        long completedProjects =
                projectRepository
                        .countByUserIdAndStatus(
                                userId,
                                "COMPLETED");

        long ongoingProjects =
                projectRepository
                        .countByUserIdAndStatus(
                                userId,
                                "IN_PROGRESS");

        long totalProjects =
                completedProjects
                        + ongoingProjects;

        /*
         * Percentages
         */

        int skillProgress = 0;

        if (totalSkills > 0) {

            skillProgress =
                    (int)
                    ((completedSkills * 100)
                            / totalSkills);
        }

        int roadmapProgress = 0;

        if (totalRoadmaps > 0) {

            roadmapProgress =
                    (int)
                    ((completedRoadmaps * 100)
                            / totalRoadmaps);
        }

        int projectProgress = 0;

        if (totalProjects > 0) {

            projectProgress =
                    (int)
                    ((completedProjects * 100)
                            / totalProjects);
        }

        /*
         * Overall Progress
         */

        int overallProgress =
                (skillProgress * 40
                        +
                        roadmapProgress * 40
                        +
                        projectProgress * 20)
                        / 100;

        /*
         * Strongest Area
         */

        long beginnerSkills =
                skillRepository
                        .countByUserIdAndSkillLevel(
                                userId,
                                "Beginner");

        long intermediateSkills =
                skillRepository
                        .countByUserIdAndSkillLevel(
                                userId,
                                "Intermediate");

        long advancedSkills =
                skillRepository
                        .countByUserIdAndSkillLevel(
                                userId,
                                "Advanced");

        String strongestArea =
                "Beginner Skills";

        if (intermediateSkills
                >= beginnerSkills
                &&
                intermediateSkills
                        >= advancedSkills) {

            strongestArea =
                    "Intermediate Skills";
        }

        if (advancedSkills
                >= beginnerSkills
                &&
                advancedSkills
                        >= intermediateSkills) {

            strongestArea =
                    "Advanced Skills";
        }

        /*
         * Next Focus Area
         */

        String nextFocusArea =
                "No Recommendation";

        for (Roadmap roadmap :
                roadmapRepository
                        .findByUserIdOrderBySequenceOrder(
                                userId)) {

            if (!roadmap
                    .getCompleted()) {

                nextFocusArea =
                        roadmap.getSkillName();

                break;
            }
        }

        return AnalyticsResponse
                .builder()
                .overallProgress(
                        overallProgress)
                .roadmapProgress(
                        roadmapProgress)
                .projectCompletionRate(
                        projectProgress)
                .completedSkills(
                        completedSkills)
                .remainingSkills(
                        remainingSkills)
                .completedRoadmaps(
                        completedRoadmaps)
                .remainingRoadmaps(
                        remainingRoadmaps)
                .strongestArea(
                        strongestArea)
                .nextFocusArea(
                        nextFocusArea)
                .build();
    }
}