package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.QuestionType;
import com.sba301.exam_generate.payloads.request.CreateQuestionTypeRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionTypeRequest;

import java.util.List;
import java.util.UUID;

public interface QuestionTypeService {
    List<QuestionType> findAll();
    QuestionType getById(UUID id);
    QuestionType create(CreateQuestionTypeRequest req);
    QuestionType update(UUID id, UpdateQuestionTypeRequest req);
    void delete(UUID id);
}
