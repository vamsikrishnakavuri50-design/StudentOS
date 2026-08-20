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
public class SubjectRequest {

    @NotBlank
    private String subjectName;

    private String subjectCode;

    private Integer credits;

    @Valid
    private List<UnitRequest> units;
}