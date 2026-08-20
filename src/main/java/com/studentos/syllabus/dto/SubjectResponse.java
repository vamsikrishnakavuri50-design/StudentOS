package com.studentos.syllabus.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectResponse {

    private Long id;

    private String subjectName;

    private String subjectCode;

    private Integer credits;

    private List<UnitResponse> units;
}