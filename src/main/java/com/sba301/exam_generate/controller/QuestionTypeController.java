package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateQuestionTypeRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionTypeRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.QuestionTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/question-types")
public class QuestionTypeController {
    @Autowired
    private QuestionTypeService questionTypeService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(questionTypeService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(questionTypeService.getById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateQuestionTypeRequest req) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(questionTypeService.create(req));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                             @Valid @RequestBody UpdateQuestionTypeRequest req) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(questionTypeService.update(id, req));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        questionTypeService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
}
