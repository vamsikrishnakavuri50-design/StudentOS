package com.studentos.resume.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResumeResponse {

    private String fullName;

    private String email;

    private String degreeName;

    private String dreamRole;

    private List<String> skills;

    private List<String> projects;

    private String summary;
}