package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Grade;
import com.sba301.exam_generate.entity.Subject;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateGradeRequest;
import com.sba301.exam_generate.payloads.request.UpdateGradeRequest;
import com.sba301.exam_generate.reporitory.GradeRepository;
import com.sba301.exam_generate.reporitory.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {
    @Autowired
    private GradeRepository gradeRepository;
    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public List<Grade> findAll() {
        return gradeRepository.findAll();
    }

    @Override
    public List<Grade> findBySubject(UUID subjectId) {
        return gradeRepository.findBySubjectId(subjectId);
    }

    @Override
    public Grade getById(UUID id) {
        return gradeRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Grade not found"));
    }

    @Override
    @Transactional
    public Grade create(CreateGradeRequest req) {
        Subject subject = subjectRepository.findById(req.getSubjectId())
                .orElseThrow(() -> new DataNotFoundException("Subject not found"));
        Grade g = Grade.builder()
                .subject(subject)
                .name(req.getName())
                .orderNo(req.getOrderNo())
                .build();
        return gradeRepository.save(g);
    }

    @Override
    @Transactional
    public Grade update(UUID id, UpdateGradeRequest req) {
        Grade g = getById(id);
        if (req.getName() != null) g.setName(req.getName());
        if (req.getOrderNo() != null) g.setOrderNo(req.getOrderNo());
        return g;
    }

    @Override
    public void delete(UUID id) {
        if (!gradeRepository.existsById(id)) throw new DataNotFoundException("Grade not found");
        gradeRepository.deleteById(id);
        gradeRepository.flush();
    }
}
