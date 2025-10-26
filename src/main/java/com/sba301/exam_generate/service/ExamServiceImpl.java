package com.sba301.exam_generate.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sba301.exam_generate.entity.*;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.GenerateExamRequest;
import com.sba301.exam_generate.reporitory.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.*;

@Service
public class ExamServiceImpl implements ExamService{
    @Autowired
    private ExamRepository examRepo;
    @Autowired
    private ExamQuestionRepository examQuestionRepo;
    @Autowired
    private ExamMatrixRepository matrixRepo;
    @Autowired
    private QuestionRepository questionRepo;
    @Autowired
    private MatrixLessonRepository matrixLessonRepo;
    @Autowired
    private TeacherRepository teacherRepo;

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public List<Exam> findByMatrix(UUID matrixId) {
        return examRepo.findByMatrixId(matrixId);
    }

    @Override
    public Exam getById(UUID id) {
        return examRepo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Exam not found"));
    }


    @Override
    @Transactional
    public Exam generate(GenerateExamRequest req) {
        ExamMatrix matrix = matrixRepo.findById(req.getMatrixId())
                .orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));

        int limit = req.getQuestionLimit() != null
                ? req.getQuestionLimit()
                : (matrix.getTotalQuestions() == null ? 10 : matrix.getTotalQuestions());

        List<MatrixLesson> linkedLessons = matrixLessonRepo.findByMatrixId(matrix.getId());
        List<UUID> lessonIds = linkedLessons.stream()
                .map(l -> l.getLesson().getId())
                .toList();

        List<Question> pool = questionRepo.findAll().stream()
                .filter(q -> lessonIds.contains(q.getLesson().getId()))
                .toList();

        Collections.shuffle(pool);
        List<Question> chosen = pool.stream().limit(limit).toList();

        // Tạo exam
        Exam exam = Exam.builder()
                .matrix(matrix)
                .title(req.getTitle() == null ? matrix.getTitle() + " - Exam" : req.getTitle())
                .header(req.getHeader())
                .exportedMeta(Map.of("questionCount", chosen.size()))
                .createdAt(OffsetDateTime.now())
                .build();

        Exam saved = examRepo.save(exam);

        int order = 1;
        for (Question q : chosen) {
            Map<String, Object> snapshot = mapper.convertValue(q, Map.class);
            ExamQuestion eq = ExamQuestion.builder()
                    .exam(saved)
                    .question(q)
                    .orderNo(order++)
                    .points(BigDecimal.valueOf(1.0))
                    .renderFormat(q.getType().getCode())
                    .snapshot(snapshot)
                    .build();
            examQuestionRepo.save(eq);
        }

        return saved;
    }

    @Override
    public List<ExamQuestion> findQuestions(UUID examId) {
        return examQuestionRepo.findByExamId(examId);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!examRepo.existsById(id)) throw new DataNotFoundException("Exam not found");
        examQuestionRepo.deleteByExamId(id);
        examRepo.deleteById(id);
    }

    @Override
    public List<Exam> findAllForAdmin() {
        return examRepo.findAll();
    }

    @Override
    public List<Exam> findMine(String currentEmail) {
        var teacher = teacherRepo.findByUserEmailIgnoreCase(currentEmail)
                .orElseThrow(() -> new DataNotFoundException("Teacher profile not found"));
        return examRepo.findByTeacherId(teacher.getId());
    }

}
