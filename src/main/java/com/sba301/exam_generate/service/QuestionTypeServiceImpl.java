package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.QuestionType;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.exception.InputException;
import com.sba301.exam_generate.payloads.request.CreateQuestionTypeRequest;
import com.sba301.exam_generate.payloads.request.UpdateQuestionTypeRequest;
import com.sba301.exam_generate.reporitory.QuestionTypeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class QuestionTypeServiceImpl implements QuestionTypeService {
    @Autowired
    private QuestionTypeRepository questionTypeRepository;

    @Override
    public List<QuestionType> findAll() {
        return questionTypeRepository.findAll();
    }

    @Override
    public QuestionType getById(UUID id) {
        return questionTypeRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("QuestionType not found"));
    }

    @Override
    @Transactional
    public QuestionType create(CreateQuestionTypeRequest req) {
        if (questionTypeRepository.existsByCodeIgnoreCase(req.getCode()))
            throw new InputException("QuestionType code already exists");
        QuestionType t = QuestionType.builder()
                .code(req.getCode().trim())
                .name(req.getName())
                .renderRules(req.getRenderRules() == null ? null : new HashMap<>(req.getRenderRules()))
                .build();
        return questionTypeRepository.save(t);
    }

    @Override
    @Transactional
    public QuestionType update(UUID id, UpdateQuestionTypeRequest req) {
        QuestionType t = getById(id);
        if (req.getCode() != null) {
            String newCode = req.getCode().trim();
            if (!newCode.equalsIgnoreCase(t.getCode()) && questionTypeRepository.existsByCodeIgnoreCase(newCode))
                throw new InputException("QuestionType code already exists");
            t.setCode(newCode);
        }
        if (req.getName() != null) t.setName(req.getName());
        if (req.getRenderRules() != null) t.setRenderRules(new HashMap<>(req.getRenderRules()));
        return t;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!questionTypeRepository.existsById(id)) throw new DataNotFoundException("QuestionType not found");
        questionTypeRepository.deleteById(id);
        questionTypeRepository.flush();
    }
}
