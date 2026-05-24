package utec.marv.proyecto1yuju_proy5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.AiRecommendation;

public interface AiRecommendationRepository extends JpaRepository<AiRecommendation, Long> {
    List<AiRecommendation> findByUserIdOrderByGeneratedAtDesc(Long userId);
}
