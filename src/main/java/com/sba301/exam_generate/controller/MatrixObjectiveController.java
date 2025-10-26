package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.MatrixObjectiveService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/matrix-objectives")
public class MatrixObjectiveController {
    @Autowired
    private MatrixObjectiveService service;

    @GetMapping("/by-matrix/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byMatrix(@PathVariable UUID matrixId) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Matrix Objective by ID");
        response.setData(service.findByMatrix(matrixId));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{matrixId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> upsert(@PathVariable UUID matrixId,
                                                                @Valid @RequestBody UpsertMatrixObjectiveRequest req) {
        var saved = service.upsert(matrixId, req);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Matrix Objective upserted");
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{matrixId}/{objectiveId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID matrixId,
                                                     @PathVariable UUID objectiveId) {
        service.delete(matrixId, objectiveId);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Matrix Objective deleted");
        return ResponseEntity.ok(response);
    }
}
