package utec.marv.proyecto1yuju_proy5.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.Progress;

public interface ProgressRepository extends JpaRepository<Progress, Long> {
    Optional<Progress> findByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
