package utec.marv.proyecto1yuju_proy5.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import utec.marv.proyecto1yuju_proy5.dto.MarketplaceDtos;
import utec.marv.proyecto1yuju_proy5.entity.*;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.AcademicMaterialRepository;
import utec.marv.proyecto1yuju_proy5.repository.MarketplaceListingRepository;
import utec.marv.proyecto1yuju_proy5.repository.MarketplaceTransactionRepository;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MarketplaceServiceTest {
    @Mock private MarketplaceListingRepository listingRepository;
    @Mock private MarketplaceTransactionRepository transactionRepository;
    @Mock private AcademicMaterialRepository materialRepository;
    @Mock private UserRepository userRepository;
    @Mock private ApiMapper mapper;
    @Mock private ApplicationEventPublisher eventPublisher;
    @InjectMocks private MarketplaceService marketplaceService;

    @Test
    void shouldDecreaseStockWhenPurchaseCompletes() {
        User seller = user(1L, "seller@test.com", "seller");
        User buyer = user(2L, "buyer@test.com", "buyer");
        MarketplaceListing listing = listing(seller);
        when(listingRepository.findByIdForPurchase(10L)).thenReturn(Optional.of(listing));
        when(userRepository.findById(2L)).thenReturn(Optional.of(buyer));
        when(transactionRepository.save(any(MarketplaceTransaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        marketplaceService.purchase(10L, new MarketplaceDtos.PurchaseRequest(PaymentMethod.STRIPE), 2L);

        assertThat(listing.getStock()).isEqualTo(1);
    }

    private MarketplaceListing listing(User seller) {
        AcademicMaterial material = new AcademicMaterial();
        material.setId(5L);
        material.setTitle("Algorithms");
        material.setDescription("Notes");
        material.setMaterialType(MaterialType.PDF);
        material.setCategory("CS");
        material.setPrice(BigDecimal.TEN);
        material.setFileUrl("https://cdn.test/a.pdf");
        material.setOwner(seller);
        MarketplaceListing listing = new MarketplaceListing();
        listing.setId(10L);
        listing.setSeller(seller);
        listing.setMaterial(material);
        listing.setTransactionType(TransactionType.SALE);
        listing.setPublicationStatus(PublicationStatus.ACTIVE);
        listing.setStock(2);
        return listing;
    }

    private User user(Long id, String email, String username) {
        User user = new User();
        user.setId(id);
        user.setFirstName(username);
        user.setLastName("Test");
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword("encoded");
        user.setAge(20);
        return user;
    }
}
