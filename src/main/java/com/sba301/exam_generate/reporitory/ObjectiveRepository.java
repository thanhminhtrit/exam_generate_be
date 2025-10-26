package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Objective;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface ObjectiveRepository extends JpaRepository<Objective, UUID> {
    List<Objective> findByLessonId(UUID lessonId);
    List<Objective> findByLessonIdAndActiveTrue(UUID lessonId);
}
