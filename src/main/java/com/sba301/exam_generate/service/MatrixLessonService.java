package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.MatrixLesson;
import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;

import java.util.List;
import java.util.UUID;

public interface MatrixLessonService {
    List<MatrixLesson> findByMatrix(UUID matrixId);
    MatrixLesson upsert(UUID matrixId, UpsertMatrixLessonRequest req);
    void delete(UUID matrixId, UUID lessonId);
}
