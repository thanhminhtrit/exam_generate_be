package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.entity.Resource;
import com.sba301.exam_generate.entity.Teacher;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateResourceRequest;
import com.sba301.exam_generate.payloads.request.UpdateResourceRequest;
import com.sba301.exam_generate.reporitory.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ResourceServiceImpl implements ResourceService {
    @Autowired
    private ResourceRepository resourceRepo;
    @Autowired
    private AppUserRepository userRepo;
    @Autowired
    private TeacherRepository teacherRepo;
    @Autowired
    private LessonRepository lessonRepo;
    @Autowired
    private ExamMatrixRepository matrixRepo;

    @Override
    public List<Resource> findAll() {
        return resourceRepo.findAll();
    }

    @Override
    public List<Resource> findByTeacher(UUID teacherId) {
        return resourceRepo.findByTeacherId(teacherId);
    }

    @Override
    public List<Resource> findByLesson(UUID lessonId) {
        return resourceRepo.findByLessonId(lessonId);
    }

    @Override
    public List<Resource> findByMatrix(UUID matrixId) {
        return resourceRepo.findByMatrixId(matrixId);
    }

    @Override
    public Resource getById(UUID id) {
        return resourceRepo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Resource not found"));
    }

    @Override
    @Transactional
    public Resource create(CreateResourceRequest req, String currentEmail, boolean isAdmin) {
        Teacher teacher;
        if (isAdmin && req.getTeacherId() != null)
            teacher = teacherRepo.findById(req.getTeacherId())
                    .orElseThrow(() -> new DataNotFoundException("Teacher not found"));
        else {
            var user = userRepo.findByEmail(currentEmail)
                    .orElseThrow(() -> new DataNotFoundException("User not found"));
            teacher = teacherRepo.findByUserId(user.getId())
                    .orElseThrow(() -> new DataNotFoundException("Teacher profile not found"));
        }

        Lesson lesson = req.getLessonId() == null ? null :
                lessonRepo.findById(req.getLessonId())
                        .orElseThrow(() -> new DataNotFoundException("Lesson not found"));

        ExamMatrix matrix = req.getMatrixId() == null ? null :
                matrixRepo.findById(req.getMatrixId())
                        .orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));

        Resource r = Resource.builder()
                .teacher(teacher)
                .lesson(lesson)
                .matrix(matrix)
                .type(req.getType())
                .name(req.getName())
                .urlOrPath(req.getUrlOrPath())
                .meta(req.getMeta())
                .build();

        return resourceRepo.save(r);
    }

    @Override
    @Transactional
    public Resource update(UUID id, UpdateResourceRequest req) {
        Resource r = getById(id);
        if (req.getType() != null) r.setType(req.getType());
        if (req.getName() != null) r.setName(req.getName());
        if (req.getUrlOrPath() != null) r.setUrlOrPath(req.getUrlOrPath());
        if (req.getMeta() != null) r.setMeta(req.getMeta());
        return r;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!resourceRepo.existsById(id)) throw new DataNotFoundException("Resource not found");
        resourceRepo.deleteById(id);
    }
}
