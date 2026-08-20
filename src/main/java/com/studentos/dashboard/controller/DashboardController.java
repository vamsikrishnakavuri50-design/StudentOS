package com.studentos.dashboard.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.
GetMapping;
import org.springframework.web.bind.annotation.
RequestMapping;
import org.springframework.web.bind.annotation.
RestController;

import com.studentos.dashboard.dto.
DashboardResponse;
import com.studentos.dashboard.service.
DashboardService;

import io.swagger.v3.oas.annotations.security.
SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.
Tag;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(
        name = "Dashboard APIs",
        description =
                "StudentOS Dashboard APIs")
public class DashboardController {

    private final DashboardService
            dashboardService;

    @GetMapping
    @SecurityRequirement(
            name = "bearerAuth")
    public DashboardResponse
    getDashboard(
            Principal principal) {

        System.out.println(
                principal.getName());

        return dashboardService
                .getDashboard(
                        principal.getName());
    }
}