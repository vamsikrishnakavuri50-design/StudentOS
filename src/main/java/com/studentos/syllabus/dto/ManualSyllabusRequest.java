package com.studentos.syllabus.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ManualSyllabusRequest {

    @NotBlank
    private String title;

    @Valid
    private List<SubjectRequest> subjects;
}