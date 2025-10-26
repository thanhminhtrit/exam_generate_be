package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class CreateExamMatrixRequest {
    private UUID teacherId;
    @NotBlank
    private String title;
    private String subjectCode;
    private Integer totalQuestions;
    private Map<String, Object> blueprint;
    private Map<String, Object> gradingRule;
    private String notes;
}
