package com.studentos.roadmap.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.studentos.roadmap.dto.*;
import com.studentos.roadmap.service.RoadmapService;

import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/roadmaps")
@RequiredArgsConstructor
@SecurityRequirement(
        name = "bearerAuth")
public class RoadmapController {

    private final RoadmapService
            roadmapService;

    @PostMapping
    public RoadmapResponse
    addRoadmap(
            Principal principal,
            @RequestBody
            RoadmapRequest request) {

        return roadmapService
                .addRoadmap(
                        principal.getName(),
                        request);
    }

    @GetMapping
    public List<RoadmapResponse>
    getRoadmaps(
            Principal principal) {

        return roadmapService
                .getRoadmaps(
                        principal.getName());
    }

    @PutMapping("/{roadmapId}")
    public RoadmapResponse
    updateRoadmap(
            @PathVariable
            Long roadmapId,
            Principal principal,
            @RequestBody
            RoadmapRequest request) {

        return roadmapService
                .updateRoadmap(
                        roadmapId,
                        principal.getName(),
                        request);
    }

    @DeleteMapping("/{roadmapId}")
    public String
    deleteRoadmap(
            @PathVariable
            Long roadmapId,
            Principal principal) {

        roadmapService
                .deleteRoadmap(
                        roadmapId,
                        principal.getName());

        return
                "Roadmap deleted successfully";
    }
    
    @PostMapping("/generate")
    public String
    generateRoadmap(
            Principal principal) {

        roadmapService
                .generateRoadmap(
                        principal.getName());

        return
                "Roadmap generated successfully";
    }
}