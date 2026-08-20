package com.studentos.syllabus.controller;

import com.studentos.syllabus.dto.ManualSyllabusRequest;
import com.studentos.syllabus.dto.SyllabusResponse;
import com.studentos.syllabus.service.SyllabusService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/syllabus")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SyllabusController {

    private final SyllabusService syllabusService;

    @PostMapping("/manual")
    public SyllabusResponse createManualSyllabus(
            @Valid
            @RequestBody ManualSyllabusRequest request,
            Authentication authentication) {

        return syllabusService.createManualSyllabus(
                request,
                authentication.getName());
    }

    @GetMapping
    public List<SyllabusResponse> getUserSyllabuses(
            Authentication authentication) {

        return syllabusService.getUserSyllabuses(
                authentication.getName());
    }

    @GetMapping("/{id}")
    public SyllabusResponse getSyllabusById(
            @PathVariable Long id,
            Authentication authentication) {

        return syllabusService.getSyllabusById(
                id,
                authentication.getName());
    }

    @DeleteMapping("/{id}")
    public String deleteSyllabus(
            @PathVariable Long id,
            Authentication authentication) {

        syllabusService.deleteSyllabus(
                id,
                authentication.getName());

        return "Syllabus deleted successfully";
    }
}