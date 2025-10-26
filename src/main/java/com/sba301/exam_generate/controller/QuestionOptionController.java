package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateQuestionOptionRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionOptionRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.QuestionOptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/question-options")
public class QuestionOptionController {
    @Autowired
    private QuestionOptionService optionService;

    @GetMapping("/by-question/{questionId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byQuestion(@PathVariable UUID questionId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(optionService.findByQuestion(questionId));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateQuestionOptionRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Created");
        response.setData(optionService.create(req));
        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/questions/{questionId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> createUnderQuestion(@PathVariable UUID questionId,
                                                 @Valid @RequestBody CreateQuestionOptionRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Created");
        response.setData(optionService.createUnderQuestion(questionId, req));
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                    @Valid @RequestBody UpdateQuestionOptionRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Updated");
        response.setData(optionService.update(id, req));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        optionService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/by-question/{questionId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> deleteByQuestion(@PathVariable UUID questionId) {
        optionService.deleteByQuestion(questionId);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        return ResponseEntity.ok(response);
    }
}
