package com.sba301.exam_generate.controller;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.payloads.request.CreateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpdateExamMatrixRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixLessonRequest;
import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;
import com.sba301.exam_generate.payloads.response.BaseResponse;
import com.sba301.exam_generate.reporitory.AppUserRepository;
import com.sba301.exam_generate.service.ExamMatrixService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(
        origins = "http://localhost:8088",
        allowedHeaders = {"Authorization", "Content-Type", "Accept"},
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
@RestController
@RequestMapping("/api/v1/exam-matrices")
public class ExamMatrixController {
    @Autowired
    private ExamMatrixService examMatrixService;
    @Autowired
    private AppUserRepository userRepo;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> list(Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var result = isAdmin
                ? examMatrixService.findAllForAdmin()
                : examMatrixService.findMine(auth.getName());
        BaseResponse response = new BaseResponse();
        response.setData(result);
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> get(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(examMatrixService.getById(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> create(@Valid @RequestBody CreateExamMatrixRequest req,
                                    Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var saved = examMatrixService.create(req, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(201);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> update(@PathVariable UUID id,
                                    @Valid @RequestBody UpdateExamMatrixRequest req,
                                    Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var saved = examMatrixService.update(id, req, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> delete(@PathVariable UUID id, Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        examMatrixService.delete(id, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/lessons")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> listLessons(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(examMatrixService.listLessons(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/lessons")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> upsertLesson(@PathVariable UUID id,
                                          @Valid @RequestBody UpsertMatrixLessonRequest req,
                                          Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var saved = examMatrixService.upsertLesson(id, req, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(201);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/lessons/{lessonId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> removeLesson(@PathVariable UUID id,
                                          @PathVariable UUID lessonId,
                                          Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        examMatrixService.removeLesson(id, lessonId, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/objectives")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> listObjectives(@PathVariable UUID id) {
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        response.setData(examMatrixService.listObjectives(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/objectives")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> upsertObjective(@PathVariable UUID id,
                                             @Valid @RequestBody UpsertMatrixObjectiveRequest req,
                                             Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var saved = examMatrixService.upsertObjective(id, req, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(201);
        response.setData(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/objectives/{objectiveId}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public ResponseEntity<?> removeObjective(@PathVariable UUID id,
                                             @PathVariable UUID objectiveId,
                                             Authentication auth) {
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        examMatrixService.removeObjective(id, objectiveId, auth.getName(), isAdmin);
        BaseResponse response = new BaseResponse();
        response.setMessage("Success");
        response.setStatus(200);
        return ResponseEntity.ok(response);
    }
}
