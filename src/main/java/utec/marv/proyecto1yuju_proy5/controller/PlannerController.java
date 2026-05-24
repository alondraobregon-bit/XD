package utec.marv.proyecto1yuju_proy5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import utec.marv.proyecto1yuju_proy5.dto.PlannerDtos.*;
import utec.marv.proyecto1yuju_proy5.security.AuthenticatedUser;
import utec.marv.proyecto1yuju_proy5.service.StudyPlannerService;

@RestController
@RequestMapping("/api/v1/planners")
@RequiredArgsConstructor
public class PlannerController {
    private final StudyPlannerService plannerService;

    @PutMapping("/me")
    public PlannerResponse upsertMine(@Valid @RequestBody UpsertPlannerRequest request,
                                      @AuthenticationPrincipal AuthenticatedUser user) {
        return plannerService.upsert(user.id(), request);
    }

    @GetMapping("/me")
    public PlannerResponse findMine(@AuthenticationPrincipal AuthenticatedUser user) {
        return plannerService.findByUser(user.id());
    }

    @GetMapping("/users/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == principal.id")
    public PlannerResponse findByUser(@PathVariable Long userId) {
        return plannerService.findByUser(userId);
    }
}
