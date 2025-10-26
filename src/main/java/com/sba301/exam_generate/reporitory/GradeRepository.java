package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GradeRepository extends JpaRepository<Grade, UUID> {
    List<Grade> findBySubjectId(UUID subjectId);
}
