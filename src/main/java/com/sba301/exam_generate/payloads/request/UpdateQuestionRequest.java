package com.sba301.exam_generate.payloads.request;

import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class UpdateQuestionRequest {
    private UUID lessonId;
    private UUID levelId;
    private UUID typeId;

    private String stem;
    private Map<String, Object> metadata;
    private String explanation;
    private Boolean isPublic;
}
