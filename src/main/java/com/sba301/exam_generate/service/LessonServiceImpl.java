package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Grade;
import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateLessonRequest;
import com.sba301.exam_generate.payloads.request.UpdateLessonRequest;
import com.sba301.exam_generate.reporitory.GradeRepository;
import com.sba301.exam_generate.reporitory.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    @Autowired
    private LessonRepository lessonRepo;
    @Autowired
    private GradeRepository gradeRepo;

    @Override
    public List<Lesson> findAll() {
        return lessonRepo.findAll();
    }

    @Override
    public List<Lesson> findByGrade(UUID gradeId) {
        return lessonRepo.findByGradeId(gradeId);
    }

    @Override
    public Lesson getById(UUID id) {
        return lessonRepo.findById(id).orElseThrow(() -> new DataNotFoundException("Lesson not found"));
    }

    @Override
    @Transactional
    public Lesson create(CreateLessonRequest req) {
        Grade grade = gradeRepo.findById(req.getGradeId())
                .orElseThrow(() -> new DataNotFoundException("Grade not found"));

        Lesson l = Lesson.builder()
                .grade(grade)
                .code(req.getCode())
                .name(req.getName())
                .summary(req.getSummary())
                .build();
        return lessonRepo.save(l);
    }

    @Override
    @Transactional
    public Lesson update(UUID id, UpdateLessonRequest req) {
        Lesson l = getById(id);
        if (req.getCode() != null) l.setCode(req.getCode());
        if (req.getName() != null) l.setName(req.getName());
        if (req.getSummary() != null) l.setSummary(req.getSummary());
        return l;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!lessonRepo.existsById(id)) throw new DataNotFoundException("Lesson not found");
        lessonRepo.deleteById(id);
        lessonRepo.flush();
    }
}
