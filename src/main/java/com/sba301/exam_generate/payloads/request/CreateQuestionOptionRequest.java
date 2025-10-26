package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CreateQuestionOptionRequest {
    @NotNull(message = "questionId is required")
    private UUID questionId;
    @NotBlank(message = "content is required")
    private String content;
    @NotNull(message = "isCorrect is required")
    private Boolean isCorrect;
    private Integer orderNo;
    private String rationale;
}
