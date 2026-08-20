package com.studentos.resume.controller;

import java.security.Principal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentos.resume.dto.ResumeResponse;
import com.studentos.resume.service.ResumeService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ResumeController {

    private final ResumeService
            resumeService;

    @GetMapping
    public ResumeResponse
    generateResume(
            Principal principal) {

        return resumeService
                .generateResume(
                        principal.getName());
    }
    
    @GetMapping("/pdf")
    public ResponseEntity<byte[]>
    downloadResumePdf(
            Principal principal) {

        byte[] pdf =
                resumeService
                        .generateResumePdf(
                                principal.getName());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=resume.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}