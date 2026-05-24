package utec.marv.proyecto1yuju_proy5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import utec.marv.proyecto1yuju_proy5.dto.RecommendationDtos.*;
import utec.marv.proyecto1yuju_proy5.security.AuthenticatedUser;
import utec.marv.proyecto1yuju_proy5.service.RecommendationService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recommendations")
@RequiredArgsConstructor
public class RecommendationController {
    private final RecommendationService recommendationService;

    @GetMapping("/me")
    public List<RecommendationResponse> findMine(@AuthenticationPrincipal AuthenticatedUser user) {
        return recommendationService.findByUser(user.id());
    }

    @PostMapping("/me")
    public ResponseEntity<RecommendationResponse> createMine(@Valid @RequestBody CreateRecommendationRequest request,
                                                            @AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recommendationService.create(user.id(), request));
    }

    @PostMapping("/me/generate")
    public ResponseEntity<RecommendationResponse> generateMine(@AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recommendationService.generateHabitRecommendationNow(user.id()));
    }

    @PostMapping("/me/ask")
    public GeminiPromptResponse askGemini(@Valid @RequestBody GeminiPromptRequest request,
                                          @AuthenticationPrincipal AuthenticatedUser user) {
        return recommendationService.askGemini(user.id(), request);
    }

    @GetMapping("/users/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == principal.id")
    public List<RecommendationResponse> findByUser(@PathVariable Long userId) {
        return recommendationService.findByUser(userId);
    }
}
