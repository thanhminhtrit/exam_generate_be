package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.entity.MatrixLesson;
import com.sba301.exam_generate.entity.MatrixLessonId;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;
import com.sba301.exam_generate.reporitory.ExamMatrixRepository;
import com.sba301.exam_generate.reporitory.LessonRepository;
import com.sba301.exam_generate.reporitory.MatrixLessonRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class MatrixLessonServiceImpl implements MatrixLessonService {
    @Autowired
    private MatrixLessonRepository repo;
    @Autowired
    private ExamMatrixRepository matrixRepo;
    @Autowired
    private LessonRepository lessonRepo;
    @Override
    public List<MatrixLesson> findByMatrix(UUID matrixId) {
        return repo.findByMatrixId(matrixId);
    }

    @Override
    @Transactional
    public MatrixLesson upsert(UUID matrixId, UpsertMatrixLessonRequest req) {
        ExamMatrix matrix = matrixRepo.findById(matrixId)
                .orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));
        Lesson lesson = lessonRepo.findById(req.getLessonId())
                .orElseThrow(() -> new DataNotFoundException("Lesson not found"));

        MatrixLessonId id = new MatrixLessonId(matrix.getId(), lesson.getId());
        MatrixLesson link = repo.findById(id).orElse(new MatrixLesson());
        link.setId(id);
        link.setMatrix(matrix);
        link.setLesson(lesson);
        link.setCoveragePercent(req.getCoveragePercent() == null ? BigDecimal.ZERO : req.getCoveragePercent());
        return repo.save(link);
    }

    @Override
    @Transactional
    public void delete(UUID matrixId, UUID lessonId) {
        MatrixLessonId id = new MatrixLessonId(matrixId, lessonId);
        if (!repo.existsById(id))
            throw new DataNotFoundException("MatrixLesson not found");
        repo.deleteById(id);
    }
}
