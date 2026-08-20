package com.studentos.skill.service;

import java.util.List; 
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.studentos.roadmap.entity.Roadmap;
import com.studentos.roadmap.repository.RoadmapRepository;
import com.studentos.skill.dto.SkillRequest;
import com.studentos.skill.dto.SkillResponse;
import com.studentos.skill.entity.Skill;
import com.studentos.skill.repository.SkillRepository;
import com.studentos.user.entity.User;
import com.studentos.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class SkillServiceImpl
        implements SkillService {

    private final SkillRepository
            skillRepository;

    private final UserRepository
            userRepository;
    
    private final RoadmapRepository
    roadmapRepository;
    
    private void syncAllRoadmaps(
            User user) {

        List<Skill> skills =
                skillRepository
                        .findByUserId(
                                user.getId());

        List<Roadmap> roadmaps =
                roadmapRepository
                        .findByUserIdOrderBySequenceOrder(
                                user.getId());

        for (Roadmap roadmap
                : roadmaps) {

            roadmap.setCompleted(
                    false);

            for (Skill skill
                    : skills) {

                if (roadmap
                        .getSkillName()
                        .trim()
                        .equalsIgnoreCase(
                                skill
                                        .getSkillName()
                                        .trim())
                	 &&
                     skill.getProgress() >= 80)
                	
                {

                    roadmap.setCompleted(
                            true);

                    break;
                }
            }

            roadmapRepository
                    .save(
                            roadmap);
        }
    }
        
    @Override
    public SkillResponse addSkill(
            String email,
            SkillRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Skill skill =
                Skill.builder()
                        .skillName(
                                request.getSkillName())
                        .skillLevel(
                                request.getSkillLevel())
                        .progress(
                                request.getProgress())
                        .completed(
                                request.getProgress()
                                        >= 100)
                        .user(user)
                        .build();

        Skill savedSkill =
                skillRepository
                        .save(skill);
        
        syncAllRoadmaps(
                user);
                        

        return SkillResponse
                .builder()
                .id(savedSkill.getId())
                .skillName(
                        savedSkill.getSkillName())
                .skillLevel(
                        savedSkill.getSkillLevel())
                .progress(
                        savedSkill.getProgress())
                .completed(
                        savedSkill.getCompleted())
                .build();
    }

    @Override
    public List<SkillResponse>
    getSkills(
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        return skillRepository
                .findByUserId(
                        user.getId())
                .stream()
                .map(skill ->
                        SkillResponse
                                .builder()
                                .id(skill.getId())
                                .skillName(
                                        skill.getSkillName())
                                .skillLevel(
                                        skill.getSkillLevel())
                                .progress(
                                        skill.getProgress())
                                .completed(
                                        skill.getCompleted())
                                .build())
                .collect(
                        Collectors.toList());
    }
    
    @Override
    public SkillResponse updateSkill(
            Long skillId,
            String email,
            SkillRequest request) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Skill skill =
                skillRepository
                        .findById(skillId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Skill not found"));

        if (!skill.getUser()
                .getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        skill.setSkillName(
                request.getSkillName());

        skill.setSkillLevel(
                request.getSkillLevel());

        skill.setProgress(
                request.getProgress());

        skill.setCompleted(
                request.getProgress() >= 100);

        Skill updatedSkill =
                skillRepository.save(skill);
        
        syncAllRoadmaps(
                user);

        return SkillResponse.builder()
                .id(updatedSkill.getId())
                .skillName(
                        updatedSkill.getSkillName())
                .skillLevel(
                        updatedSkill.getSkillLevel())
                .progress(
                        updatedSkill.getProgress())
                .completed(
                        updatedSkill.getCompleted())
                .build();
    }
    
    @Override
    public void deleteSkill(
            Long skillId,
            String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "User not found"));

        Skill skill =
                skillRepository
                        .findById(skillId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Skill not found"));

        if (!skill.getUser()
                .getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "Unauthorized");
        }

        skillRepository.delete(skill);
        
        syncAllRoadmaps(
                user);
    }
}