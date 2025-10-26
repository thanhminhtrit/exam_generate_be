package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateLessonRequest;
import com.sba301.exam_generate.payloads.request.UpdateLessonRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.LessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lessons")
@RequiredArgsConstructor
public class LessonController {
    @Autowired
    private LessonService lessonService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(lessonService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-grade/{gradeId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byGrade(@PathVariable UUID gradeId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(lessonService.findByGrade(gradeId));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(lessonService.getById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateLessonRequest req) {
        var saved = lessonService.create(req);
        BaseResponse response = new BaseResponse();
        response.setData(saved);
        response.setStatus(201);
        response.setMessage("Created");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                       @Valid @RequestBody UpdateLessonRequest req) {
        var saved = lessonService.update(id, req);
        BaseResponse response = new BaseResponse();
        response.setData(saved);
        response.setStatus(200);
        response.setMessage("Updated");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        lessonService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}
