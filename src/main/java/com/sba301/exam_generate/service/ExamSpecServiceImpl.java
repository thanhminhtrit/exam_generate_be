package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.entity.ExamSpec;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.CreateExamSpecRequest;
import com.sba301.exam_generate.reporitory.ExamMatrixRepository;
import com.sba301.exam_generate.reporitory.ExamSpecRepository;
import jakarta.transaction.Transactional;
import org.hibernate.type.descriptor.java.OffsetDateTimeJavaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class ExamSpecServiceImpl implements ExamSpecService{
    @Autowired
    private ExamSpecRepository repo;
    @Autowired
    private ExamMatrixRepository matrixRepo;

    @Override
    public List<ExamSpec> findByMatrix(UUID matrixId) {
        return repo.findByMatrixIdOrderByVersionDesc(matrixId);
    }

    @Override
    public ExamSpec getById(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new DataNotFoundException("ExamSpec not found"));
    }

    @Override
    @Transactional
    public ExamSpec create(CreateExamSpecRequest req) {
        ExamMatrix matrix = matrixRepo.findById(req.getMatrixId())
                .orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));

        int nextVersion = repo.findByMatrixIdOrderByVersionDesc(matrix.getId())
                .stream().mapToInt(ExamSpec::getVersion).max().orElse(0) + 1;

        ExamSpec spec = ExamSpec.builder()
                .matrix(matrix)
                .name(req.getName())
                .content(req.getContent())
                .version(nextVersion)
                .createdAt(OffsetDateTime.now())
                .build();

        return repo.save(spec);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!repo.existsById(id)) throw new DataNotFoundException("ExamSpec not found");
        repo.deleteById(id);
    }
}
