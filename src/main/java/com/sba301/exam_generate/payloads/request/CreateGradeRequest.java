package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateGradeRequest {
    @NotNull(message = "subjectId is required")
    private UUID subjectId;

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "orderNo is required")
    private Integer orderNo;
}
