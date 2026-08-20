package com.studentos.syllabus.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SyllabusResponse {

    private Long id;

    private String title;

    private String uploadType;

    private LocalDateTime uploadedAt;

    private List<SubjectResponse> subjects;
}