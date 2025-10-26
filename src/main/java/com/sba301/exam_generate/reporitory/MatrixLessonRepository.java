package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.MatrixLesson;
import com.sba301.exam_generate.entity.MatrixLessonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MatrixLessonRepository extends JpaRepository<MatrixLesson, MatrixLessonId> {
    List<MatrixLesson> findByMatrixId(UUID matrixId);
    void deleteByMatrixIdAndLessonId(UUID matrixId, UUID lessonId);
}
