package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.MaterialDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.AcademicMaterial;
import utec.marv.proyecto1yuju_proy5.entity.User;
import utec.marv.proyecto1yuju_proy5.exception.ForbiddenOperationException;
import utec.marv.proyecto1yuju_proy5.exception.ResourceNotFoundException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.AcademicMaterialRepository;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialService {
    private final AcademicMaterialRepository materialRepository;
    private final UserRepository userRepository;
    private final ApiMapper mapper;

    @Transactional
    public MaterialResponse create(CreateMaterialRequest request, Long ownerId) {
        User owner = userRepository.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException("Owner not found"));
        AcademicMaterial material = new AcademicMaterial();
        apply(material, request.title(), request.description(), request.materialType(), request.category(), request.price(),
                request.fileUrl(), true);
        material.setOwner(owner);
        return mapper.toMaterialResponse(materialRepository.save(material));
    }

    @Transactional(readOnly = true)
    public List<MaterialResponse> findAll(String category) {
        List<AcademicMaterial> materials = category == null
                ? materialRepository.findAll()
                : materialRepository.findByCategoryIgnoreCaseAndAvailableTrue(category);
        return materials.stream().map(mapper::toMaterialResponse).toList();
    }

    @Transactional(readOnly = true)
    public MaterialResponse findById(Long id) {
        return mapper.toMaterialResponse(getMaterial(id));
    }

    @Transactional
    public MaterialResponse update(Long id, UpdateMaterialRequest request, Long userId) {
        AcademicMaterial material = getMaterial(id);
        assertOwner(material, userId);
        apply(material, request.title(), request.description(), request.materialType(), request.category(), request.price(),
                request.fileUrl(), request.available());
        return mapper.toMaterialResponse(material);
    }

    @Transactional
    public void delete(Long id, Long userId) {
        AcademicMaterial material = getMaterial(id);
        assertOwner(material, userId);
        materialRepository.delete(material);
    }

    private AcademicMaterial getMaterial(Long id) {
        return materialRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Material not found"));
    }

    private void assertOwner(AcademicMaterial material, Long userId) {
        if (!material.getOwner().getId().equals(userId)) {
            throw new ForbiddenOperationException("Only the owner can modify this material");
        }
    }

    private void apply(AcademicMaterial material, String title, String description,
                       utec.marv.proyecto1yuju_proy5.entity.MaterialType type, String category,
                       java.math.BigDecimal price, String fileUrl, boolean available) {
        material.setTitle(title);
        material.setDescription(description);
        material.setMaterialType(type);
        material.setCategory(category);
        material.setPrice(price);
        material.setFileUrl(fileUrl);
        material.setAvailable(available);
    }
}
