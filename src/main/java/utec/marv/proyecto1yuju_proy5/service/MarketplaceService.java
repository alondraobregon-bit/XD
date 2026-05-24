package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.MarketplaceDtos.*;
import utec.marv.proyecto1yuju_proy5.entity.*;
import utec.marv.proyecto1yuju_proy5.event.TransactionCompletedEvent;
import utec.marv.proyecto1yuju_proy5.exception.ForbiddenOperationException;
import utec.marv.proyecto1yuju_proy5.exception.InvalidOperationException;
import utec.marv.proyecto1yuju_proy5.exception.ResourceNotFoundException;
import utec.marv.proyecto1yuju_proy5.exception.StockUnavailableException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.AcademicMaterialRepository;
import utec.marv.proyecto1yuju_proy5.repository.MarketplaceListingRepository;
import utec.marv.proyecto1yuju_proy5.repository.MarketplaceTransactionRepository;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarketplaceService {
    private final MarketplaceListingRepository listingRepository;
    private final MarketplaceTransactionRepository transactionRepository;
    private final AcademicMaterialRepository materialRepository;
    private final UserRepository userRepository;
    private final ApiMapper mapper;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public ListingResponse createListing(CreateListingRequest request, Long sellerId) {
        User seller = userRepository.findById(sellerId).orElseThrow(() -> new ResourceNotFoundException("Seller not found"));
        AcademicMaterial material = materialRepository.findById(request.materialId())
                .orElseThrow(() -> new ResourceNotFoundException("Material not found"));
        if (!material.getOwner().getId().equals(sellerId)) {
            throw new ForbiddenOperationException("Only the owner can publish this material");
        }
        MarketplaceListing listing = new MarketplaceListing();
        listing.setMaterial(material);
        listing.setSeller(seller);
        listing.setTransactionType(request.transactionType());
        listing.setStock(request.stock());
        listing.setPublicationStatus(request.stock() > 0 ? PublicationStatus.ACTIVE : PublicationStatus.SOLD_OUT);
        return mapper.toListingResponse(listingRepository.save(listing));
    }

    @Transactional(readOnly = true)
    public List<ListingResponse> findActiveListings() {
        return listingRepository.findByPublicationStatus(PublicationStatus.ACTIVE).stream()
                .map(mapper::toListingResponse).toList();
    }

    @Transactional
    public ListingResponse updateListing(Long id, UpdateListingRequest request, Long sellerId) {
        MarketplaceListing listing = getListing(id);
        if (!listing.getSeller().getId().equals(sellerId)) {
            throw new ForbiddenOperationException("Only the seller can update this listing");
        }
        listing.setPublicationStatus(request.publicationStatus());
        listing.setStock(request.stock());
        return mapper.toListingResponse(listing);
    }

    @Transactional
    public TransactionResponse purchase(Long listingId, PurchaseRequest request, Long buyerId) {
        MarketplaceListing listing = listingRepository.findByIdForPurchase(listingId)
                .orElseThrow(() -> new ResourceNotFoundException("Listing not found"));
        if (listing.getSeller().getId().equals(buyerId)) {
            throw new InvalidOperationException("Seller cannot buy own material");
        }
        if (listing.getPublicationStatus() != PublicationStatus.ACTIVE || listing.getStock() <= 0) {
            throw new StockUnavailableException("Listing has no available stock");
        }
        User buyer = userRepository.findById(buyerId).orElseThrow(() -> new ResourceNotFoundException("Buyer not found"));
        listing.setStock(listing.getStock() - 1);
        if (listing.getStock() == 0) {
            listing.setPublicationStatus(PublicationStatus.SOLD_OUT);
        }
        MarketplaceTransaction transaction = new MarketplaceTransaction();
        transaction.setBuyer(buyer);
        transaction.setSeller(listing.getSeller());
        transaction.setMaterial(listing.getMaterial());
        transaction.setAmount(listing.getMaterial().getPrice());
        transaction.setPaymentMethod(request.paymentMethod());
        transaction.setStatus(TransactionStatus.COMPLETED);
        MarketplaceTransaction saved = transactionRepository.save(transaction);
        eventPublisher.publishEvent(new TransactionCompletedEvent(saved.getId(), buyer.getEmail(),
                listing.getMaterial().getTitle(), saved.getAmount()));
        return mapper.toTransactionResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> findBuyerTransactions(Long buyerId) {
        return transactionRepository.findByBuyerId(buyerId).stream().map(mapper::toTransactionResponse).toList();
    }

    private MarketplaceListing getListing(Long id) {
        return listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing not found"));
    }
}
