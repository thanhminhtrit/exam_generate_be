package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateObjectiveRequest {
    @NotNull
    private UUID lessonId;
    private String code;
    @NotBlank
    private String content;
    private String tags;
    private Boolean active = Boolean.TRUE;
}
