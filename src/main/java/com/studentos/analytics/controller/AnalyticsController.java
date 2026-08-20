package com.studentos.analytics.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentos.analytics.dto.AnalyticsResponse;
import com.studentos.analytics.service.AnalyticsService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class AnalyticsController {

    private final AnalyticsService
            analyticsService;

    @GetMapping
    public AnalyticsResponse
    getAnalytics(
            Principal principal) {

        return analyticsService
                .getAnalytics(
                        principal.getName());
    }
}