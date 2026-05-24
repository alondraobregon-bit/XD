package utec.marv.proyecto1yuju_proy5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import utec.marv.proyecto1yuju_proy5.dto.MaterialDtos.*;
import utec.marv.proyecto1yuju_proy5.security.AuthenticatedUser;
import utec.marv.proyecto1yuju_proy5.service.MaterialService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/materials")
@RequiredArgsConstructor
public class MaterialController {
    private final MaterialService materialService;

    @GetMapping
    public List<MaterialResponse> findAll(@RequestParam(required = false) String category) {
        return materialService.findAll(category);
    }

    @GetMapping("/{id}")
    public MaterialResponse findById(@PathVariable Long id) {
        return materialService.findById(id);
    }

    @PostMapping
    public ResponseEntity<MaterialResponse> create(@Valid @RequestBody CreateMaterialRequest request,
                                                   @AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(materialService.create(request, user.id()));
    }

    @PutMapping("/{id}")
    public MaterialResponse update(@PathVariable Long id, @Valid @RequestBody UpdateMaterialRequest request,
                                   @AuthenticationPrincipal AuthenticatedUser user) {
        return materialService.update(id, request, user.id());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, @AuthenticationPrincipal AuthenticatedUser user) {
        materialService.delete(id, user.id());
        return ResponseEntity.noContent().build();
    }
}
