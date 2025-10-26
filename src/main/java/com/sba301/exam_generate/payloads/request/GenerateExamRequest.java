package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class GenerateExamRequest {
    @NotNull
    private UUID matrixId;
    private String title;
    private Map<String, Object> header;
    private Integer questionLimit;
}
