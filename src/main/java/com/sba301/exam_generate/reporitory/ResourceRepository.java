package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {
    List<Resource> findByTeacherId(UUID teacherId);
    List<Resource> findByLessonId(UUID lessonId);
    List<Resource> findByMatrixId(UUID matrixId);
}
