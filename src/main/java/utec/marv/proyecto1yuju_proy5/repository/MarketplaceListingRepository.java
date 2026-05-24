package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.MarketplaceListing;
import com.example.proyecto_dbp.entity.PublicationStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

public interface MarketplaceListingRepository extends JpaRepository<MarketplaceListing, Long> {
    List<MarketplaceListing> findByPublicationStatus(PublicationStatus status);

    @Lock(LockModeType.OPTIMISTIC)
    @Query("select l from MarketplaceListing l where l.id = :id")
    Optional<MarketplaceListing> findByIdForPurchase(@Param("id") Long id);
}
