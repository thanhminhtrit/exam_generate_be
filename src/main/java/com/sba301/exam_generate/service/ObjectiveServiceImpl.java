package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Lesson;
import com.sba301.exam_generate.entity.Objective;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateObjectiveRequest;
import com.sba301.exam_generate.payloads.request.UpdateObjectiveRequest;
import com.sba301.exam_generate.reporitory.LessonRepository;
import com.sba301.exam_generate.reporitory.ObjectiveRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ObjectiveServiceImpl implements ObjectiveService {
    @Autowired
    private ObjectiveRepository objectiveRepo;
    @Autowired
    private LessonRepository lessonRepo;

    @Override
    public List<Objective> findAll() {
        return objectiveRepo.findAll();
    }

    @Override
    public List<Objective> findByLesson(UUID lessonId, boolean onlyActive) {
        return onlyActive ? objectiveRepo.findByLessonIdAndActiveTrue(lessonId)
                : objectiveRepo.findByLessonId(lessonId);
    }

    @Override
    public Objective getById(UUID id) {
        return objectiveRepo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Objective not found"));
    }

    @Override
    @Transactional
    public Objective create(CreateObjectiveRequest req) {
        Lesson lesson = lessonRepo.findById(req.getLessonId())
                .orElseThrow(() -> new DataNotFoundException("Lesson not found"));
        Objective o = Objective.builder()
                .lesson(lesson)
                .code(req.getCode())
                .content(req.getContent())
                .tags(req.getTags())
                .active(req.getActive() == null ? Boolean.TRUE : req.getActive())
                .build();
        return objectiveRepo.save(o);
    }

    @Override
    @Transactional
    public Objective update(UUID id, UpdateObjectiveRequest req) {
        Objective o = getById(id);
        if (req.getCode() != null) o.setCode(req.getCode());
        if (req.getContent() != null) o.setContent(req.getContent());
        if (req.getTags() != null) o.setTags(req.getTags());
        if (req.getActive() != null) o.setActive(req.getActive());
        return o;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!objectiveRepo.existsById(id)) throw new DataNotFoundException("Objective not found");
        objectiveRepo.deleteById(id);
        objectiveRepo.flush();
    }
}
