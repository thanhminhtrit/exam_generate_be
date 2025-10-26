package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Question;
import com.sba301.exam_generate.payloads.request.CreateQuestionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionRequest;

import java.util.List;
import java.util.UUID;

public interface QuestionService {
    List<Question> findAll();
    List<Question> findByLesson(UUID lessonId);
    Question getById(UUID id);
    Question create(CreateQuestionRequest req);
    Question update(UUID id, UpdateQuestionRequest req);
    void delete(UUID id);
}
