package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.QuestionOption;
import com.sba301.exam_generate.payloads.request.CreateQuestionOptionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionOptionRequest;

import java.util.List;
import java.util.UUID;

public interface QuestionOptionService {
    List<QuestionOption> findByQuestion(UUID questionId);
    QuestionOption getById(UUID id);
    QuestionOption create(CreateQuestionOptionRequest req);
    QuestionOption createUnderQuestion(UUID questionId, CreateQuestionOptionRequest req); // tiện dùng endpoint nested
    QuestionOption update(UUID id, UpdateQuestionOptionRequest req);
    void delete(UUID id);
    void deleteByQuestion(UUID questionId);
}
