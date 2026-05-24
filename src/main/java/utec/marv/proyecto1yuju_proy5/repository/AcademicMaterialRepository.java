package utec.marv.proyecto1yuju_proy5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.AcademicMaterial;

public interface AcademicMaterialRepository extends JpaRepository<AcademicMaterial, Long> {
    List<AcademicMaterial> findByCategoryIgnoreCaseAndAvailableTrue(String category);
    List<AcademicMaterial> findByOwnerId(Long ownerId);
}
