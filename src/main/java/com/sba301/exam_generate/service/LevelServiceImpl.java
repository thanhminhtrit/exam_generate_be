package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.Level;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.exception.InputException;
import com.sba301.exam_generate.payloads.request.CreateLevelRequest;
import com.sba301.exam_generate.payloads.request.UpdateLevelRequest;
import com.sba301.exam_generate.reporitory.LevelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LevelServiceImpl implements LevelService{
    @Autowired
    private LevelRepository levelRepository;
    @Override
    public List<Level> findAll() {
        return levelRepository.findAll();
    }

    @Override
    public Level getById(UUID id) {
        return levelRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("Level not found"));
    }

    @Override
    @Transactional
    public Level create(CreateLevelRequest req) {
        if (levelRepository.existsByCodeIgnoreCase(req.getCode()))
            throw new InputException("Level code already exists");
        Level l = Level.builder()
                .code(req.getCode().trim())
                .name(req.getName())
                .weightDefault(req.getWeightDefault())
                .build();
        return levelRepository.save(l);
    }

    @Override
    @Transactional
    public Level update(UUID id, UpdateLevelRequest req) {
        Level l = getById(id);
        if (req.getCode() != null) {
            String newCode = req.getCode().trim();
            if (!newCode.equalsIgnoreCase(l.getCode()) && levelRepository.existsByCodeIgnoreCase(newCode))
                throw new InputException("Level code already exists");
            l.setCode(newCode);
        }
        if (req.getName() != null) l.setName(req.getName());
        if (req.getWeightDefault() != null) l.setWeightDefault(req.getWeightDefault());
        return l;
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!levelRepository.existsById(id)) throw new DataNotFoundException("Level not found");
        levelRepository.deleteById(id);
        levelRepository.flush();
    }
}
