package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.entity.Resource;
import com.sba301.exam_generate.payloads.request.CreateResourceRequest;
import com.sba301.exam_generate.payloads.request.UpdateResourceRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.service.ResourceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/resources")
public class ResourceController {
    @Autowired
    private ResourceService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> listAll() {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(service.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(service.getById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateResourceRequest req,
                                                         Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var saved = service.create(req, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(201);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                         @Valid @RequestBody UpdateResourceRequest req) {
        var saved = service.update(id, req);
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
        response.setMessage("Deleted");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
}
