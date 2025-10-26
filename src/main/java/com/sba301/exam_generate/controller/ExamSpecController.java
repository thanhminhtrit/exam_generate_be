package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateExamSpecRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.ExamSpecService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Exam Spec Controller", description = "APIs for managing exam specifications")
@RestController
@RequestMapping("/api/v1/exam-specs")
public class ExamSpecController {
    @Autowired
    private ExamSpecService service;

    @Operation(summary = "Get all exam specifications", description = "Retrieve a list of all exam specifications")
    @GetMapping("/by-matrix/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byMatrix(@PathVariable UUID matrixId) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setData(service.findByMatrix(matrixId));
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get exam specification by ID", description = "Retrieve an exam specification by its unique ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(service.getById(id));
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Create a new exam specification", description = "Create a new exam specification with the provided details")
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateExamSpecRequest req) {
        var saved = service.create(req);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        service.delete(id);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
}
