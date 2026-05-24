package utec.marv.proyecto1yuju_proy5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import utec.marv.proyecto1yuju_proy5.dto.MarketplaceDtos.*;
import utec.marv.proyecto1yuju_proy5.security.AuthenticatedUser;
import utec.marv.proyecto1yuju_proy5.service.MarketplaceService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/marketplace")
@RequiredArgsConstructor
public class MarketplaceController {
    private final MarketplaceService marketplaceService;

    @GetMapping
    public List<ListingResponse> findActiveListings() {
        return marketplaceService.findActiveListings();
    }

    @PostMapping("/listings")
    public ResponseEntity<ListingResponse> createListing(@Valid @RequestBody CreateListingRequest request,
                                                                         @AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marketplaceService.createListing(request, user.id()));
    }

    @PatchMapping("/listings/{id}")
    public ListingResponse updateListing(@PathVariable Long id, @Valid @RequestBody UpdateListingRequest request,
                                         @AuthenticationPrincipal AuthenticatedUser user) {
        return marketplaceService.updateListing(id, request, user.id());
    }

    @PostMapping("/listings/{id}/purchase")
    public ResponseEntity<TransactionResponse> purchase(@PathVariable Long id, @Valid @RequestBody PurchaseRequest request,
                                                       @AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(marketplaceService.purchase(id, request, user.id()));
    }

    @GetMapping("/transactions/me")
    public List<TransactionResponse> myTransactions(@AuthenticationPrincipal AuthenticatedUser user) {
        return marketplaceService.findBuyerTransactions(user.id());
    }
}
