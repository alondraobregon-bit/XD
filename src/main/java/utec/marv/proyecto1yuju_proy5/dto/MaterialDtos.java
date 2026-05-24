package utec.marv.proyecto1yuju_proy5.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import utec.marv.proyecto1yuju_proy5.entity.MaterialType;

import java.math.BigDecimal;
import java.time.Instant;

public final class MaterialDtos {
    private MaterialDtos() {
    }

    public record CreateMaterialRequest(
            @NotBlank @Size(max = 140) String title,
            @NotBlank @Size(max = 1000) String description,
            @NotNull MaterialType materialType,
            @NotBlank @Size(max = 80) String category,
            @NotNull @DecimalMin("0.00") BigDecimal price,
            @NotBlank String fileUrl) {
    }

    public record UpdateMaterialRequest(
            @NotBlank @Size(max = 140) String title,
            @NotBlank @Size(max = 1000) String description,
            @NotNull MaterialType materialType,
            @NotBlank @Size(max = 80) String category,
            @NotNull @DecimalMin("0.00") BigDecimal price,
            @NotBlank String fileUrl,
            boolean available) {
    }

    public record MaterialResponse(
            Long id,
            String title,
            String description,
            MaterialType materialType,
            String category,
            BigDecimal price,
            String fileUrl,
            Instant publishedAt,
            boolean available,
            Long ownerId,
            String ownerUsername) {
    }
}
