package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Teacher;
import com.sba301.exam_generate.payloads.request.CreateTeacherRequest;
import com.sba301.exam_generate.payloads.request.UpdateTeacherRequest;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface TeacherService {
    List<Teacher> findAll();
    Teacher getById(UUID id);
    Teacher create(CreateTeacherRequest createTeacherRequest);
    Teacher update(UUID id, UpdateTeacherRequest updateTeacherRequest);
    void delete(UUID id);
}
