package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Exam;
import com.sba301.exam_generate.entity.ExamQuestion;
import com.sba301.exam_generate.payloads.request.GenerateExamRequest;

import java.util.List;
import java.util.UUID;

public interface ExamService {
    List<Exam> findByMatrix(UUID matrixId);
    Exam getById(UUID id);
    Exam generate(GenerateExamRequest req);
    List<ExamQuestion> findQuestions(UUID examId);
    void delete(UUID id);
    List<Exam> findAllForAdmin();
    List<Exam> findMine(String currentEmail);
}
