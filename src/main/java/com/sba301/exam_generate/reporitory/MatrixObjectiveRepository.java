package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.MatrixObjective;
import com.sba301.exam_generate.entity.MatrixObjectiveId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface MatrixObjectiveRepository extends JpaRepository<MatrixObjective, MatrixObjectiveId> {
    List<MatrixObjective> findByMatrixId(UUID matrixId);
    void deleteByMatrixIdAndObjectiveId(UUID matrixId, UUID objectiveId);
}
