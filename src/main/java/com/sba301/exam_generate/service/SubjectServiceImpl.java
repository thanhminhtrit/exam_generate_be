package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Subject;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.exception.InputException;
import com.sba301.exam_generate.payloads.request.CreateSubjectRequest;
import com.sba301.exam_generate.payloads.request.UpdateSubjectRequest;
import com.sba301.exam_generate.reporitory.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public List<Subject> findAll() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject findById(UUID id) {
        return subjectRepository.findById(id).orElseThrow(() -> new DataNotFoundException("Subject not found"));
    }

    @Override
    @Transactional
    public Subject create(CreateSubjectRequest req) {
        if (subjectRepository.existsByCodeIgnoreCase(req.getCode()))
            throw new InputException("Subject code already exists");
        Subject s = Subject.builder()
                .code(req.getCode().trim())
                .name(req.getName())
                .description(req.getDescription())
                .build();
        return subjectRepository.save(s);
    }

    @Override
    @Transactional
    public Subject update(UUID id, UpdateSubjectRequest req) {
        Subject s = findById(id);
        if (req.getCode() != null) {
            String newCode = req.getCode().trim();
            if (!newCode.equalsIgnoreCase(s.getCode()) && subjectRepository.existsByCodeIgnoreCase(newCode))
                throw new InputException("Subject code already exists");
            s.setCode(newCode);
        }
        if (req.getName() != null) s.setName(req.getName());
        if (req.getDescription() != null) s.setDescription(req.getDescription());
        return s;
    }

    @Override
    public void deleteById(UUID id) {
        if (!subjectRepository.findById(id).isPresent()) {
            throw new DataNotFoundException("Subject not found");
        }
        subjectRepository.deleteById(id);
    }
}
