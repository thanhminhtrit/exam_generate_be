package com.sba301.exam_generate.payloads.request;

import lombok.Data;

import java.util.Map;

@Data
public class UpdateExamMatrixRequest {
    private String title;
    private String subjectCode;
    private Integer totalQuestions;
    private Map<String, Object> blueprint;
    private Map<String, Object> gradingRule;
    private String notes;
}
