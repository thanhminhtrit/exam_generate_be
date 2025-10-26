package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.GenerateExamRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.ExamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Exam Controller", description = "APIs for managing exams")
@RestController
@RequestMapping("/api/v1/exams")
public class ExamController {
    @Autowired
    private ExamService examService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> list(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var result = isAdmin
                ? examService.findAllForAdmin()
                : examService.findMine(auth.getName());
        BaseResponse response = new BaseResponse();
        response.setData(result);
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all exams", description = "Retrieve a list of all exams")
    @GetMapping("/by-matrix/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byMatrix(@PathVariable UUID matrixId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Exams by Matrix ID");
        response.setData(examService.findByMatrix(matrixId));
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get exam by ID", description = "Retrieve an exam by its unique ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Exam by ID");
        response.setData(examService.getById(id));
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Generate a new exam", description = "Generate a new exam based on the provided criteria")
    @PostMapping("/generate")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> generate(@Valid @RequestBody GenerateExamRequest req) {
        var saved = examService.generate(req);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Exam generated");
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get questions for an exam", description = "Retrieve all questions associated with a specific exam")
    @GetMapping("/{id}/questions")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> questions(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Questions for Exam ID");
        response.setData(examService.findQuestions(id));
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete an exam", description = "Delete an exam by its unique ID")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        examService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        return ResponseEntity.ok(response);
    }
}
