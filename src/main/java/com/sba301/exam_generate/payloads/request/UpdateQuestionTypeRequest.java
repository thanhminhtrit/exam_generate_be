package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Map;

@Data
public class UpdateQuestionTypeRequest {
    @Size(max = 50)
    private String code;

    @Size(max = 255)
    private String name;

    private Map<String, Object> renderRules;
}
