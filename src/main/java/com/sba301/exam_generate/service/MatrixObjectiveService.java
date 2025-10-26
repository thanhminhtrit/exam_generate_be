package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.MatrixObjective;
import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;

import java.util.List;
import java.util.UUID;

public interface MatrixObjectiveService {
    List<MatrixObjective> findByMatrix(UUID matrixId);
    MatrixObjective upsert(UUID matrixId, UpsertMatrixObjectiveRequest req);
    void delete(UUID matrixId, UUID objectiveId);
}
