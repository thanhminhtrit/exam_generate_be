package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.entity.MatrixLesson;
import com.sba301.exam_generate.entity.MatrixObjective;
import com.sba301.exam_generate.payloads.request.CreateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpdateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;

import java.util.List;
import java.util.UUID;

public interface ExamMatrixService {
    List<ExamMatrix> findAllForAdmin();
    List<ExamMatrix> findMine(String currentEmail);

    ExamMatrix getById(UUID id);

    ExamMatrix create(CreateExamMatrixRequest req, String currentEmail, boolean isAdmin);
    ExamMatrix update(UUID id, UpdateExamMatrixRequest req, String currentEmail, boolean isAdmin);
    void delete(UUID id, String currentEmail, boolean isAdmin);

    List<MatrixLesson> listLessons(UUID matrixId);
    MatrixLesson upsertLesson(UUID matrixId, UpsertMatrixLessonRequest req, String currentEmail, boolean isAdmin);
    void removeLesson(UUID matrixId, UUID lessonId, String currentEmail, boolean isAdmin);

    List<MatrixObjective> listObjectives(UUID matrixId);
    MatrixObjective upsertObjective(UUID matrixId, UpsertMatrixObjectiveRequest req, String currentEmail, boolean isAdmin);
    void removeObjective(UUID matrixId, UUID objectiveId, String currentEmail, boolean isAdmin);

}
