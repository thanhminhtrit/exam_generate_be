package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.payloads.request.CreateLessonRequest;
import com.sba301.exam_generate.payloads.request.UpdateLessonRequest;

import java.util.List;
import java.util.UUID;

public interface LessonService {
    List<Lesson> findAll();
    List<Lesson> findByGrade(UUID gradeId);
    Lesson getById(UUID id);
    Lesson create(CreateLessonRequest req);
    Lesson update(UUID id, UpdateLessonRequest req);
    void delete(UUID id);
}
