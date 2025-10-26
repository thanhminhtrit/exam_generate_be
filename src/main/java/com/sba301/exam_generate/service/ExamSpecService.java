package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamSpec;
import com.sba301.exam_generate.payloads.request.CreateExamSpecRequest;

import java.util.List;
import java.util.UUID;

public interface ExamSpecService {
    List<ExamSpec> findByMatrix(UUID matrixId);
    ExamSpec getById(UUID id);
    ExamSpec create(CreateExamSpecRequest req);
    void delete(UUID id);
}
