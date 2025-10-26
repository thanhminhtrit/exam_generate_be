package com.sba301.exam_generate.payloads.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
public class UpsertMatrixObjectiveRequest {
    @NotNull
    private UUID objectiveId;
    private Integer requiredCount;
    private Map<String, Object> levelDistribution;
}
