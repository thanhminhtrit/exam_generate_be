package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.*;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpdateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;
import com.sba301.exam_generate.reporitory.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ExamMatrixServiceImpl implements ExamMatrixService {
    @Autowired
    private ExamMatrixRepository matrixRepo;
    @Autowired
    private TeacherRepository teacherRepo;
    @Autowired
    private AppUserRepository userRepo;
    @Autowired
    private LessonRepository lessonRepo;
    @Autowired
    private ObjectiveRepository objectiveRepo;
    @Autowired
    private MatrixLessonRepository matrixLessonRepo;
    @Autowired
    private MatrixObjectiveRepository matrixObjectiveRepo;

    @Override
    public List<ExamMatrix> findAllForAdmin() {
        return matrixRepo.findAll();
    }

    @Override
    public List<ExamMatrix> findMine(String currentEmail) {
        var teacher = teacherRepo.findByUserEmailIgnoreCase(currentEmail)
                .orElseThrow(() -> new DataNotFoundException("Teacher profile not found"));
        return matrixRepo.findByTeacherId(teacher.getId());
    }

    @Override
    public ExamMatrix getById(UUID id) {
        return matrixRepo.findById(id).orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));
    }

    @Override
    @Transactional
    public ExamMatrix create(CreateExamMatrixRequest req, String currentEmail, boolean isAdmin) {
        Teacher owner = resolveOwnerTeacher(req.getTeacherId(), currentEmail, isAdmin);

        ExamMatrix m = ExamMatrix.builder()
                .teacher(owner)
                .title(req.getTitle())
                .subjectCode(req.getSubjectCode())
                .totalQuestions(req.getTotalQuestions())
                .blueprint(req.getBlueprint() == null ? null : new HashMap<>(req.getBlueprint()))
                .gradingRule(req.getGradingRule() == null ? null : new HashMap<>(req.getGradingRule()))
                .notes(req.getNotes())
                .build();

        return matrixRepo.save(m);
    }

    @Override
    @Transactional
    public ExamMatrix update(UUID id, UpdateExamMatrixRequest req, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(id);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);

        if (req.getTitle() != null) m.setTitle(req.getTitle());
        if (req.getSubjectCode() != null) m.setSubjectCode(req.getSubjectCode());
        if (req.getTotalQuestions() != null) m.setTotalQuestions(req.getTotalQuestions());
        if (req.getBlueprint() != null) m.setBlueprint(new HashMap<>(req.getBlueprint()));
        if (req.getGradingRule() != null) m.setGradingRule(new HashMap<>(req.getGradingRule()));
        if (req.getNotes() != null) m.setNotes(req.getNotes());

        return m;
    }

    @Override
    public void delete(UUID id, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(id);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);
        matrixRepo.delete(m);
        matrixRepo.flush();
    }

    @Override
    public List<MatrixLesson> listLessons(UUID matrixId) {
        return matrixLessonRepo.findByMatrixId(matrixId);
    }

    @Override
    @Transactional
    public MatrixLesson upsertLesson(UUID matrixId, UpsertMatrixLessonRequest req, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(matrixId);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);

        Lesson lesson = lessonRepo.findById(req.getLessonId())
                .orElseThrow(() -> new DataNotFoundException("Lesson not found"));

        MatrixLessonId id = new MatrixLessonId(matrixId, lesson.getId());
        MatrixLesson link = matrixLessonRepo.findById(id).orElse(new MatrixLesson());
        link.setId(id);
        link.setMatrix(m);
        link.setLesson(lesson);
        link.setCoveragePercent(req.getCoveragePercent() == null ? BigDecimal.ZERO : req.getCoveragePercent());

        return matrixLessonRepo.save(link);
    }

    @Override
    @Transactional
    public void removeLesson(UUID matrixId, UUID lessonId, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(matrixId);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);
        matrixLessonRepo.deleteByMatrixIdAndLessonId(matrixId, lessonId);
    }

    @Override
    public List<MatrixObjective> listObjectives(UUID matrixId) {
        return matrixObjectiveRepo.findByMatrixId(matrixId);
    }

    @Override
    @Transactional
    public MatrixObjective upsertObjective(UUID matrixId, UpsertMatrixObjectiveRequest req, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(matrixId);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);

        Objective obj = objectiveRepo.findById(req.getObjectiveId())
                .orElseThrow(() -> new DataNotFoundException("Objective not found"));

        MatrixObjectiveId id = new MatrixObjectiveId(matrixId, obj.getId());
        MatrixObjective link = matrixObjectiveRepo.findById(id).orElse(new MatrixObjective());
        link.setId(id);
        link.setMatrix(m);
        link.setObjective(obj);
        link.setRequiredCount(req.getRequiredCount());
        link.setLevelDistribution(req.getLevelDistribution());

        return matrixObjectiveRepo.save(link);
    }

    @Override
    @Transactional
    public void removeObjective(UUID matrixId, UUID objectiveId, String currentEmail, boolean isAdmin) {
        ExamMatrix m = getById(matrixId);
        ensureOwnerOrAdmin(m, currentEmail, isAdmin);
        matrixObjectiveRepo.deleteByMatrixIdAndObjectiveId(matrixId, objectiveId);
    }
    private Teacher resolveOwnerTeacher(UUID teacherId, String currentEmail, boolean isAdmin) {
        if (isAdmin && teacherId != null) {
            return teacherRepo.findById(teacherId).orElseThrow(() -> new DataNotFoundException("Teacher not found"));
        }
        var user = userRepo.findByEmail(currentEmail).orElseThrow(() -> new DataNotFoundException("User not found"));
        return teacherRepo.findByUserId(user.getId()).orElseThrow(() -> new DataNotFoundException("Teacher profile not found"));
    }

    private void ensureOwnerOrAdmin(ExamMatrix m, String currentEmail, boolean isAdmin) {
        if (isAdmin) return;
        var user = userRepo.findByEmail(currentEmail).orElseThrow(() -> new DataNotFoundException("User not found"));
        var myTeacher = teacherRepo.findByUserId(user.getId()).orElseThrow(() -> new DataNotFoundException("Teacher profile not found"));
        if (!Objects.equals(m.getTeacher().getId(), myTeacher.getId()))
            throw new org.springframework.security.access.AccessDeniedException("Forbidden");
    }
}
