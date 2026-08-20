package com.studentos.syllabus.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitResponse {

    private Long id;

    private Integer unitNumber;

    private String title;

    private String topics;
}