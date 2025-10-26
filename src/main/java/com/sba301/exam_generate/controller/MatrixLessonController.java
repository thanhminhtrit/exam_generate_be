package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.MatrixLessonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/matrix-lessons")
public class MatrixLessonController {
    @Autowired
    private MatrixLessonService service;
    @GetMapping("/by-matrix/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byMatrix(@PathVariable UUID matrixId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setData(service.findByMatrix(matrixId));
        response.setMessage("success");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> upsert(@PathVariable UUID matrixId,
                                                             @Valid @RequestBody UpsertMatrixLessonRequest req) {
        var saved = service.upsert(matrixId, req);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setData(saved);
        response.setMessage("Created/Updated");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{matrixId}/{lessonId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID matrixId, @PathVariable UUID lessonId) {
        service.delete(matrixId, lessonId);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        return ResponseEntity.ok(response);
    }
}
