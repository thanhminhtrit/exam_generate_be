package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;

@Data
public class UpdateTeacherRequest {
    @NotBlank(message = "Full name is required")
    private String fullName;
    @NotBlank(message = "School is required")
    private String school;
    private Map<String, Object> preferences;
}
