package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.QuestionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuestionTypeRepository extends JpaRepository<QuestionType, UUID> {
    boolean existsByCodeIgnoreCase(String code);
    Optional<QuestionType> findByCodeIgnoreCase(String code);
}
