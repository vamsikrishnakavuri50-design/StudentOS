package com.studentos.recommendation.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.*;

import com.studentos.recommendation.dto.
RecommendationResponse;
import com.studentos.recommendation.service.
RecommendationService;

import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
@SecurityRequirement(
        name = "bearerAuth")
public class RecommendationController {

    private final RecommendationService
            recommendationService;

    @GetMapping
    public RecommendationResponse
    getRecommendation(
            Principal principal) {

        return recommendationService
                .getRecommendation(
                        principal.getName());
    }
}