package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.entity.Teacher;
import com.sba301.exam_generate.payloads.request.CreateTeacherRequest;
import com.sba301.exam_generate.payloads.request.UpdateTeacherRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.reporitory.AppUserRepository;
import com.sba301.exam_generate.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {
    @Autowired
    private final TeacherService teacherService;
    @Autowired
    private final AppUserRepository userRepo;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> findAll() {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(teacherService.findAll());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> getById(@PathVariable UUID id, Authentication auth) {
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Success");
        response.setData(teacherService.getById(id));
        ensureOwnerOrAdmin(auth, teacherService.getById(id).getUser().getId());
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateTeacherRequest req) {
        BaseResponse response = new BaseResponse();
        response.setStatus(201);
        response.setMessage("Created");
        response.setData(teacherService.create(req));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                                        @Valid @RequestBody UpdateTeacherRequest req,
                                                        Authentication auth) {
        Teacher current = teacherService.getById(id);
        ensureOwnerOrAdmin(auth, current.getUser().getId());

        Teacher saved = teacherService.update(id, req);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Updated");
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        teacherService.delete(id);
        BaseResponse response = new BaseResponse();
        response.setStatus(200);
        response.setMessage("Deleted");
        return ResponseEntity.ok(response);
    }

    private void ensureOwnerOrAdmin(Authentication auth, UUID ownerUserId) {
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (isAdmin) return;

        var me = userRepo.findByEmail(auth.getName()).orElse(null);
        if (me == null || !Objects.equals(me.getId(), ownerUserId)) {
            throw new org.springframework.security.access.AccessDeniedException("Forbidden");
        }
    }
}
