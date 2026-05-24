package utec.marv.proyecto1yuju_proy5.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public final class ProgressDtos {
    private ProgressDtos() {
    }

    public record UpdateProgressRequest(
            @NotNull @Min(0) Integer studyHours,
            @NotNull @Min(0) Integer completedGoals,
            @NotNull @Min(0) Integer currentStreak,
            @NotNull @Min(1) @Max(10) Integer motivationLevel) {
    }

    public record ProgressResponse(
            Long id,
            Long userId,
            Integer studyHours,
            Integer completedGoals,
            Integer currentStreak,
            Integer motivationLevel,
            Instant lastUpdatedAt) {
    }
}
