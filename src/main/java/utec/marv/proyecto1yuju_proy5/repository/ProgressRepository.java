package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.Progress;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressRepository extends JpaRepository<Progress, Long> {
    Optional<Progress> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
