package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateSubjectRequest;
import com.sba301.exam_generate.payloads.request.UpdateSubjectRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/subjects")
@RequiredArgsConstructor
public class SubjectController {
    @Autowired
    private SubjectService subjectService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(subjectService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(subjectService.findById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateSubjectRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(201);
        response.setMessage("Created");
        response.setData(subjectService.create(req));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                        @Valid @RequestBody UpdateSubjectRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Updated");
        response.setData(subjectService.update(id, req));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        subjectService.deleteById(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        response.setData(null);
        return ResponseEntity.ok(response);
    }
}
