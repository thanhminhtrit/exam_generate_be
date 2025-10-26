package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateSubjectRequest {
    @Size(max = 50)
    private String code;

    @Size(max = 255)
    private String name;

    @Size(max = 1000)
    private String description;
}
