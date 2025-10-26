package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class CreateQuestionRequest {
    @NotNull(message = "lessonId is required")
    private UUID lessonId;
    @NotNull(message = "levelId is required")
    private UUID levelId;
    @NotNull(message = "typeId is required")
    private UUID typeId;

    @NotBlank(message = "content is required")
    private String stem;

    private Map<String, Object> metadata;
    private String explanation;
    private Boolean isPublic = Boolean.TRUE;
}
