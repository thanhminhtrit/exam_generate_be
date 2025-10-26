package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateSubjectRequest {
    @NotBlank(message = "code is required")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "name is required")
    @Size(max = 255)
    private String name;

    @Size(max = 1000)
    private String description;
}
