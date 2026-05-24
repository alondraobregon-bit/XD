package utec.marv.proyecto1yuju_proy5.dto;

import com.example.proyecto_dbp.entity.PlanStatus;
import com.example.proyecto_dbp.entity.Priority;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public final class PlannerDtos {
    private PlannerDtos() {
    }

    public record UpsertPlannerRequest(
            @NotBlank @Size(max = 250) String weeklyGoal,
            @NotNull @Min(1) Integer targetHours,
            @NotNull LocalDate startDate,
            @NotNull @FutureOrPresent LocalDate endDate,
            @NotNull Priority priority,
            @NotNull PlanStatus planStatus) {
    }

    public record PlannerResponse(
            Long id,
            Long userId,
            String weeklyGoal,
            Integer targetHours,
            LocalDate startDate,
            LocalDate endDate,
            Priority priority,
            PlanStatus planStatus) {
    }
}
