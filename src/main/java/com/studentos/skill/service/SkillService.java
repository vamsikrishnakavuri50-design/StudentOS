package com.studentos.skill.service;

import java.util.List;

import com.studentos.skill.dto.*;

public interface SkillService {

    SkillResponse addSkill(
            String email,
            SkillRequest request);

    List<SkillResponse>
    getSkills(
            String email);
    
    SkillResponse updateSkill(
            Long skillId,
            String email,
            SkillRequest request);

    void deleteSkill(
            Long skillId,
            String email);
}