package com.sba301.exam_generate.reporitory;


import com.sba301.exam_generate.entity.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LevelRepository extends JpaRepository<Level, UUID> {
    boolean existsByCodeIgnoreCase(String code);
    Optional<Level> findByCodeIgnoreCase(String code);

}
