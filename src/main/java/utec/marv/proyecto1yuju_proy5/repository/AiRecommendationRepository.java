package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.AiRecommendation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AiRecommendationRepository extends JpaRepository<AiRecommendation, Long> {
    List<AiRecommendation> findByUserIdOrderByGeneratedAtDesc(Long userId);
}
