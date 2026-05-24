package utec.marv.proyecto1yuju_proy5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import utec.marv.proyecto1yuju_proy5.dto.ProgressDtos.*;
import utec.marv.proyecto1yuju_proy5.security.AuthenticatedUser;
import utec.marv.proyecto1yuju_proy5.service.ProgressService;
import utec.marv.proyecto1yuju_proy5.service.RecommendationService;

@RestController
@RequestMapping("/api/v1/progress")
@RequiredArgsConstructor
public class ProgressController {
    private final ProgressService progressService;
    private final RecommendationService recommendationService;

    @PutMapping("/me")
    public ProgressResponse updateMine(@Valid @RequestBody UpdateProgressRequest request,
                                                    @AuthenticationPrincipal AuthenticatedUser user) {
        ProgressResponse response = progressService.update(user.id(), request);
        recommendationService.generateHabitRecommendation(user.id());
        return response;
    }

    @GetMapping("/me")
    public ProgressResponse findMine(@AuthenticationPrincipal AuthenticatedUser user) {
        return progressService.findByUser(user.id());
    }

    @GetMapping("/users/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == principal.id")
    public ProgressResponse findByUser(@PathVariable Long userId) {
        return progressService.findByUser(userId);
    }
}
