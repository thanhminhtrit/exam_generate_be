package com.sba301.exam_generate.reporitory;

import com.sba301.exam_generate.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, UUID> {
    Optional<Teacher> findByUserId(UUID userId);
    Optional<Teacher> findByUserEmailIgnoreCase(String email);
    boolean existsByUserId(UUID userId);
}
