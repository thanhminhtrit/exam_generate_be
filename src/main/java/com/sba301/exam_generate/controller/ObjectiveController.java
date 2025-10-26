package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.payloads.request.CreateObjectiveRequest;
import com.sba301.exam_generate.payloads.request.UpdateObjectiveRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.ObjectiveService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/objectives")
public class ObjectiveController {
    @Autowired
    private ObjectiveService objectiveService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setData(objectiveService.findAll());
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-lesson/{lessonId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> byLesson(@PathVariable UUID lessonId,
                                                                  @RequestParam(defaultValue = "false") boolean activeOnly) {
        var list = objectiveService.findByLesson(lessonId, activeOnly);
        BaseResponse response = new BaseResponse();
        response.setData(list);
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setData(objectiveService.getById(id));
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateObjectiveRequest req) {
        var saved = objectiveService.create(req);
        BaseResponse response = new BaseResponse();
        response.setData(saved);
        response.setMessage("Created");
        response.setStatus(201);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                          @Valid @RequestBody UpdateObjectiveRequest req) {
        var saved = objectiveService.update(id, req);
        BaseResponse response = new BaseResponse();
        response.setData(saved);
        response.setMessage("Updated");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        objectiveService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
}
