package com.sba301.exam_generate.service;

import com.sba301.exam_generate.entity.ExamMatrix;
import com.sba301.exam_generate.entity.MatrixObjective;
import com.sba301.exam_generate.entity.MatrixObjectiveId;
import com.sba301.exam_generate.entity.Objective;
import com.sba301.exam_generate.exception.DataNotFoundException;
import com.sba301.exam_generate.payloads.request.UpsertMatrixObjectiveRequest;
import com.sba301.exam_generate.reporitory.ExamMatrixRepository;
import com.sba301.exam_generate.reporitory.MatrixObjectiveRepository;
import com.sba301.exam_generate.reporitory.ObjectiveRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MatrixObjectiveServiceImpl implements MatrixObjectiveService{
    @Autowired
    private MatrixObjectiveRepository repo;
    @Autowired
    private ExamMatrixRepository matrixRepo;
    @Autowired
    private ObjectiveRepository objectiveRepo;
    @Override
    public List<MatrixObjective> findByMatrix(UUID matrixId) {
        return repo.findByMatrixId(matrixId);
    }

    @Override
    @Transactional
    public MatrixObjective upsert(UUID matrixId, UpsertMatrixObjectiveRequest req) {
        ExamMatrix matrix = matrixRepo.findById(matrixId)
                .orElseThrow(() -> new DataNotFoundException("ExamMatrix not found"));
        Objective obj = objectiveRepo.findById(req.getObjectiveId())
                .orElseThrow(() -> new DataNotFoundException("Objective not found"));

        MatrixObjectiveId id = new MatrixObjectiveId(matrix.getId(), obj.getId());
        MatrixObjective link = repo.findById(id).orElse(new MatrixObjective());
        link.setId(id);
        link.setMatrix(matrix);
        link.setObjective(obj);
        link.setRequiredCount(req.getRequiredCount());
        link.setLevelDistribution(req.getLevelDistribution());

        return repo.save(link);
    }

    @Override
    @Transactional
    public void delete(UUID matrixId, UUID objectiveId) {
        MatrixObjectiveId id = new MatrixObjectiveId(matrixId, objectiveId);
        if (!repo.existsById(id))
            throw new DataNotFoundException("MatrixObjective not found");
        repo.deleteById(id);
    }
}
