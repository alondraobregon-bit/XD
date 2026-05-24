package utec.marv.proyecto1yuju_proy5.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.StudyPlanner;

public interface StudyPlannerRepository extends JpaRepository<StudyPlanner, Long> {
    Optional<StudyPlanner> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
