package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Level;
import com.sba301.exam_generate.payloads.request.CreateLevelRequest;
import com.sba301.exam_generate.payloads.request.UpdateLevelRequest;

import java.util.List;
import java.util.UUID;

public interface LevelService {
    List<Level> findAll();
    Level getById(UUID id);
    Level create(CreateLevelRequest req);
    Level update(UUID id, UpdateLevelRequest req);
    void delete(UUID id);
}
