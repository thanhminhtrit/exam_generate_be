package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class CreateExamSpecRequest {
    @NotNull
    private UUID matrixId;
    @NotBlank
    private String name;
    private Map<String, Object> content;
}
