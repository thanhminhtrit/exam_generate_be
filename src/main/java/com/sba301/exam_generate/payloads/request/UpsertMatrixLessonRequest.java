package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class UpsertMatrixLessonRequest {
    @NotNull
    private UUID lessonId;
    private BigDecimal coveragePercent;
}
