package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Resource;
import com.sba301.exam_generate.payloads.request.CreateResourceRequest;
import com.sba301.exam_generate.payloads.request.UpdateResourceRequest;

import java.util.List;
import java.util.UUID;

public interface ResourceService {
    List<Resource> findAll();
    List<Resource> findByTeacher(UUID teacherId);
    List<Resource> findByLesson(UUID lessonId);
    List<Resource> findByMatrix(UUID matrixId);

    Resource getById(UUID id);
    Resource create(CreateResourceRequest req, String currentEmail, boolean isAdmin);
    Resource update(UUID id, UpdateResourceRequest req);
    void delete(UUID id);
}
