package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.ExamMatrix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamMatrixRepository extends JpaRepository<ExamMatrix, UUID> {
    List<ExamMatrix> findByTeacherId(UUID teacherId);
}
