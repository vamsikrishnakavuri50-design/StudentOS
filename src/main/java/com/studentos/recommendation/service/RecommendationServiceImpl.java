package com.studentos.recommendation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.studentos.recommendation.dto.
RecommendationResponse;
import com.studentos.roadmap.entity.Roadmap;
import com.studentos.roadmap.repository.
RoadmapRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.
UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl
        implements RecommendationService {

    private final UserRepository
            userRepository;

    private final RoadmapRepository
            roadmapRepository;

    @Override
    public RecommendationResponse
    getRecommendation(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        List<Roadmap> roadmaps =
                roadmapRepository
                        .findByUserIdOrderBySequenceOrder(
                                user.getId());

        for (Roadmap roadmap
                : roadmaps) {

            if (!roadmap.getCompleted()) {

                return RecommendationResponse
                        .builder()

                        .recommendedSkill(
                                roadmap.getSkillName())

                        .reason(
                                "This skill is the next step towards becoming a "
                                        + user.getDreamRole())

                        .build();
            }
        }

        return RecommendationResponse
                .builder()

                .recommendedSkill(
                        "None")

                .reason(
                        "Congratulations! You completed your roadmap.")

                .build();
    }
}