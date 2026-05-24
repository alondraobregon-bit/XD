package utec.marv.proyecto1yuju_proy5.dto;


import jakarta.validation.constraints.*;
import utec.marv.proyecto1yuju_proy5.entity.RecommendationType;

import java.time.Instant;

public final class RecommendationDtos {
    private RecommendationDtos() {
    }

    public record CreateRecommendationRequest(
            @NotBlank String content,
            @NotNull RecommendationType recommendationType,
            @NotNull @Min(1) @Max(100) Integer relevance) {
    }

    public record RecommendationResponse(
            Long id,
            Long userId,
            String content,
            RecommendationType recommendationType,
            Integer relevance,
            Instant generatedAt) {
    }

    public record GeminiPromptRequest(@NotBlank @Size(max = 1200) String prompt) {
    }

    public record GeminiPromptResponse(String answer, Instant generatedAt) {
    }
}
