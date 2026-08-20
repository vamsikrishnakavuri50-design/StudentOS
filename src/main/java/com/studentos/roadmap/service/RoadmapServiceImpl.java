package com.studentos.roadmap.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.studentos.roadmap.dto.*;
import com.studentos.roadmap.entity.Roadmap;
import com.studentos.roadmap.repository.RoadmapRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoadmapServiceImpl
        implements RoadmapService {

    private final RoadmapRepository
            roadmapRepository;

    private final UserRepository
            userRepository;

    @Override
    public RoadmapResponse addRoadmap(
            String email,
            RoadmapRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Roadmap roadmap =
                Roadmap.builder()
                        .skillName(
                                request.getSkillName())
                        .sequenceOrder(
                                request.getSequenceOrder())
                        .completed(
                                request.getCompleted())
                        .user(user)
                        .build();

        return mapToResponse(
                roadmapRepository
                        .save(roadmap));
    }

    @Override
    public List<RoadmapResponse>
    getRoadmaps(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        return roadmapRepository
                .findByUserIdOrderBySequenceOrder(
                        user.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(
                        Collectors.toList());
    }

    @Override
    public RoadmapResponse updateRoadmap(
            Long roadmapId,
            String email,
            RoadmapRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Roadmap roadmap =
                roadmapRepository
                        .findById(
                                roadmapId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Roadmap not found"));

        if (!roadmap.getUser()
                .getId()
                .equals(
                        user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        roadmap.setSkillName(
                request.getSkillName());

        roadmap.setSequenceOrder(
                request.getSequenceOrder());

        roadmap.setCompleted(
                request.getCompleted());

        return mapToResponse(
                roadmapRepository
                        .save(roadmap));
    }

    @Override
    public void deleteRoadmap(
            Long roadmapId,
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Roadmap roadmap =
                roadmapRepository
                        .findById(
                                roadmapId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Roadmap not found"));

        if (!roadmap.getUser()
                .getId()
                .equals(
                        user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        roadmapRepository
                .delete(roadmap);
    }

    private RoadmapResponse
    mapToResponse(
            Roadmap roadmap) {

        return RoadmapResponse
                .builder()
                .id(
                        roadmap.getId())
                .skillName(
                        roadmap.getSkillName())
                .sequenceOrder(
                        roadmap.getSequenceOrder())
                .completed(
                        roadmap.getCompleted())
                .build();
    }
    
    @Override
    public void generateRoadmap(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        String dreamRole =
                user.getDreamRole();

        List<String> skills =
                new ArrayList<>();

        if ("AI Engineer"
                .equalsIgnoreCase(
                        dreamRole)) {

            skills =
                    List.of(
                            "Java",
                            "Python",
                            "Machine Learning",
                            "Deep Learning",
                            "TensorFlow",
                            "Projects",
                            "Interview Preparation");
        }

        else if ("Full Stack Developer"
                .equalsIgnoreCase(
                        dreamRole)) {

            skills =
                    List.of(
                            "Java",
                            "Spring Boot",
                            "React",
                            "PostgreSQL",
                            "Docker",
                            "Projects");
        }

        else if ("Data Scientist"
                .equalsIgnoreCase(
                        dreamRole)) {

            skills =
                    List.of(
                            "Python",
                            "Statistics",
                            "Machine Learning",
                            "Pandas",
                            "Projects");
        }

        roadmapRepository
                .deleteAll(
                        roadmapRepository
                                .findByUserIdOrderBySequenceOrder(
                                        user.getId()));

        int order = 1;

        for (String skill
                : skills) {

            Roadmap roadmap =
                    Roadmap.builder()
                            .skillName(skill)
                            .sequenceOrder(order++)
                            .completed(false)
                            .user(user)
                            .build();

            roadmapRepository
                    .save(roadmap);
        }
    }
}