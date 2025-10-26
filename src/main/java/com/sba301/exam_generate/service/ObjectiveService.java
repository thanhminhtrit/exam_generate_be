package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Objective;
import com.sba301.exam_generate.payloads.request.CreateObjectiveRequest;
import com.sba301.exam_generate.payloads.request.UpdateObjectiveRequest;

import java.util.List;
import java.util.UUID;

public interface ObjectiveService {
    List<Objective> findAll();
    List<Objective> findByLesson(UUID lessonId, boolean onlyActive);
    Objective getById(UUID id);
    Objective create(CreateObjectiveRequest req);
    Objective update(UUID id, UpdateObjectiveRequest req);
    void delete(UUID id);
}
