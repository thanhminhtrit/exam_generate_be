package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.entity.Grade;
import com.sba301.exam_generate.payloads.request.CreateGradeRequest;
import com.sba301.exam_generate.payloads.request.UpdateGradeRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/grades")
@RequiredArgsConstructor
public class GradeController {
    @Autowired
    private GradeService gradeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(gradeService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-subject/{subjectId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> bySubject(@PathVariable UUID subjectId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(gradeService.findBySubject(subjectId));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(gradeService.getById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateGradeRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(201);
        response.setMessage("Created");
        response.setData(gradeService.create(req));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                      @Valid @RequestBody UpdateGradeRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Updated");
        Grade saved = gradeService.update(id, req);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        gradeService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}
