package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Subject;
import com.sba301.exam_generate.payloads.request.CreateSubjectRequest;
import com.sba301.exam_generate.payloads.request.UpdateSubjectRequest;

import java.util.List;
import java.util.UUID;

public interface SubjectService {
    List<Subject> findAll();
    Subject findById(UUID id);
    Subject create(CreateSubjectRequest req);
    Subject update(UUID id, UpdateSubjectRequest req);
    void deleteById(UUID id);
}
