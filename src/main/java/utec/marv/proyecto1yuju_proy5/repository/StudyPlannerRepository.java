package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.StudyPlanner;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudyPlannerRepository extends JpaRepository<StudyPlanner, Long> {
    Optional<StudyPlanner> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
