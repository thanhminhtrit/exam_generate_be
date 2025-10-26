package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamRepository extends JpaRepository<Exam, UUID> {
    List<Exam> findByMatrixId(UUID matrixId);
    @Query("SELECT e FROM Exam e WHERE e.matrix.teacher.id = :teacherId")
    List<Exam> findByTeacherId(UUID teacherId);}
