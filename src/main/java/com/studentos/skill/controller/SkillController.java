package com.studentos.skill.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.studentos.skill.dto.*;
import com.studentos.skill.service.SkillService;

import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
@SecurityRequirement(
        name = "bearerAuth")
@Tag(
        name = "Skills APIs",
        description =
        "StudentOS Skills APIs")
public class SkillController {

    private final SkillService
            skillService;

    @PostMapping
    public SkillResponse
    addSkill(
            Principal principal,
            @RequestBody
            SkillRequest request) {

        return skillService
                .addSkill(
                        principal.getName(),
                        request);
    }

    @GetMapping
    public List<SkillResponse>
    getSkills(
            Principal principal) {

        return skillService
                .getSkills(
                        principal.getName());
    }
    
    @PutMapping("/{skillId}")
    public SkillResponse updateSkill(
            @PathVariable Long skillId,
            Principal principal,
            @RequestBody SkillRequest request) {

        return skillService.updateSkill(
                skillId,
                principal.getName(),
                request);
    }

    @DeleteMapping("/{skillId}")
    public String deleteSkill(
            @PathVariable Long skillId,
            Principal principal) {

        skillService.deleteSkill(
                skillId,
                principal.getName());

        return "Skill deleted successfully";
    }
}