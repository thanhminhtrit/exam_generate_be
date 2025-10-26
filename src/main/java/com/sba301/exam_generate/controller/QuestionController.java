package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateQuestionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setData(questionService.findAll());
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-lesson/{lessonId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byLesson(@PathVariable UUID lessonId) {
        BaseResponse response = new BaseResponse();
        response.setData(questionService.findByLesson(lessonId));
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setData(questionService.getById(id));
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateQuestionRequest req) {
        BaseResponse response = new BaseResponse();
        response.setData(questionService.create(req));
        response.setMessage("Created");
        response.setStatus(201);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                         @Valid @RequestBody UpdateQuestionRequest req) {
        BaseResponse response = new BaseResponse();
        response.setData(questionService.update(id, req));
        response.setMessage("Updated");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        questionService.delete(id);
        BaseResponse res = new BaseResponse();
        res.setMessage("Success");
        res.setStatus(200);
        return ResponseEntity.ok(res);
    }
}
