package com.studentos.syllabus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UnitRequest {

    @NotNull
    private Integer unitNumber;

    @NotBlank
    private String title;

    @NotBlank
    private String topics;
}