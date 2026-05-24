package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.AcademicMaterial;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademicMaterialRepository extends JpaRepository<AcademicMaterial, Long> {
    List<AcademicMaterial> findByCategoryIgnoreCaseAndAvailableTrue(String category);
    List<AcademicMaterial> findByOwnerId(Long ownerId);
}
