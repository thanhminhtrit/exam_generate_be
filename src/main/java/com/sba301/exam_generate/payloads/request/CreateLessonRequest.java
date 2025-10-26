package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateLessonRequest {
    @NotNull(message = "gradeId is required")
    private UUID gradeId;

    private String code;

    @NotBlank(message = "name is required")
    private String name;

    private String summary;
}
