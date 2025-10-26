package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateLevelRequest {
    @Size(max = 50, message = "code must be at most 50 characters")
    private String code;
    @Size(max = 100, message = "name must be at most 100 characters")
    private String name;
    private Integer weightDefault;
}
