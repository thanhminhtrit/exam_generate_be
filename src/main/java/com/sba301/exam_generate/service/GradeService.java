package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Grade;
import com.sba301.exam_generate.payloads.request.CreateGradeRequest;
import com.sba301.exam_generate.payloads.request.UpdateGradeRequest;

import java.util.List;
import java.util.UUID;

public interface GradeService {
    List<Grade> findAll();
    List<Grade> findBySubject(UUID subjectId);
    Grade getById(UUID id);
    Grade create(CreateGradeRequest req);
    Grade update(UUID id, UpdateGradeRequest req);
    void delete(UUID id);
}
