package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface SubjectRepository extends JpaRepository<Subject, UUID> {
    boolean existsByCodeIgnoreCase(String code);
    Optional<Subject> findByCodeIgnoreCase(String code);
}
