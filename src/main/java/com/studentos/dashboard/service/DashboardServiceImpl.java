package com.studentos.dashboard.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.studentos.dashboard.dto.DashboardResponse;
import com.studentos.project.repository.ProjectRepository;
import com.studentos.roadmap.entity.Roadmap;
import com.studentos.roadmap.repository.RoadmapRepository;
import com.studentos.skill.repository.SkillRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl
        implements DashboardService {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final RoadmapRepository
    roadmapRepository;

    @Override
    public DashboardResponse getDashboard(
            String email) {

        User user =
                userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));
        
        long totalRoadmaps =
                roadmapRepository
                        .countByUserId(
                                user.getId());

        long completedRoadmaps =
                roadmapRepository
                        .countByUserIdAndCompleted(
                                user.getId(),
                                true);

        int roadmapProgress = 0;
        
        String recommendedSkill =
                "No Recommendation";

        if (totalRoadmaps > 0) {

            roadmapProgress =
                    (int)
                    ((completedRoadmaps
                            * 100)
                            / totalRoadmaps);
            
            
            
            List<Roadmap> roadmaps =
                    roadmapRepository
                            .findByUserIdOrderBySequenceOrder(
                                    user.getId());

            for (Roadmap roadmap
                    : roadmaps) {

                if (!roadmap.getCompleted()) {

                    recommendedSkill =
                            roadmap
                                    .getSkillName();

                    break;
                }
            }
        }

        return DashboardResponse.builder()

                .fullName(
                        user.getFullName())

                .degreeName(
                        user.getDegreeName())

                .semester(
                        user.getSemester())

                .dreamRole(
                        user.getDreamRole())

                .totalSkills(
                        (int)
                        skillRepository
                                .countByUserId(
                                        user.getId()))

                .beginnerSkills(
                        (int)
                        skillRepository
                                .countByUserIdAndSkillLevel(
                                        user.getId(),
                                        "Beginner"))

                .intermediateSkills(
                        (int)
                        skillRepository
                                .countByUserIdAndSkillLevel(
                                        user.getId(),
                                        "Intermediate"))

                .advancedSkills(
                        (int)
                        skillRepository
                                .countByUserIdAndSkillLevel(
                                        user.getId(),
                                        "Advanced"))

                .completedProjects(
                        (int)
                        projectRepository
                                .countByUserIdAndStatus(
                                        user.getId(),
                                        "COMPLETED"))

                .ongoingProjects(
                        (int)
                        projectRepository
                                .countByUserIdAndStatus(
                                        user.getId(),
                                        "IN_PROGRESS"))

                .roadmapProgress(
                        roadmapProgress)

                .recommendedSkill(
                        recommendedSkill)

                .build();
    }
}