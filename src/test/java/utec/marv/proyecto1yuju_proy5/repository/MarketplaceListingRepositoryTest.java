package utec.marv.proyecto1yuju_proy5.repository;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import utec.marv.proyecto1yuju_proy5.entity.*;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class MarketplaceListingRepositoryTest {
    @Autowired private UserRepository userRepository;
    @Autowired private AcademicMaterialRepository materialRepository;
    @Autowired private MarketplaceListingRepository listingRepository;

    @Test
    void shouldFindActiveListingsWhenPublicationStatusIsActive() {
        User user = userRepository.save(user());
        AcademicMaterial material = materialRepository.save(material(user));
        MarketplaceListing listing = new MarketplaceListing();
        listing.setMaterial(material);
        listing.setSeller(user);
        listing.setTransactionType(TransactionType.SALE);
        listing.setPublicationStatus(PublicationStatus.ACTIVE);
        listing.setStock(2);
        listingRepository.save(listing);

        assertThat(listingRepository.findByPublicationStatus(PublicationStatus.ACTIVE)).hasSize(1);
    }

    private User user() {
        User user = new User();
        user.setFirstName("Luis");
        user.setLastName("Ramos");
        user.setEmail("luis@test.com");
        user.setPassword("encoded");
        user.setUsername("luis");
        user.setAge(22);
        return user;
    }

    private AcademicMaterial material(User owner) {
        AcademicMaterial material = new AcademicMaterial();
        material.setTitle("DBP Notes");
        material.setDescription("Complete notes");
        material.setMaterialType(MaterialType.PDF);
        material.setCategory("Backend");
        material.setPrice(BigDecimal.TEN);
        material.setFileUrl("https://cdn.test/dbp.pdf");
        material.setOwner(owner);
        return material;
    }
}
