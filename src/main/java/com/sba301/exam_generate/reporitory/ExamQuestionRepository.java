package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.ExamQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, UUID> {
    List<ExamQuestion> findByExamId(UUID examId);
    void deleteByExamId(UUID examId);
}
