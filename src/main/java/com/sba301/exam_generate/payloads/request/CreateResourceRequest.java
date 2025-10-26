package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class CreateResourceRequest {
    private UUID teacherId;
    private UUID lessonId;
    private UUID matrixId;

    @NotBlank
    private String type;
    private String name;
    @NotBlank
    private String urlOrPath;
    private Map<String, Object> meta;
}
