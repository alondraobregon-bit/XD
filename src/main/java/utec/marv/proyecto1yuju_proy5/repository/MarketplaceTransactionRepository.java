package com.example.proyecto_dbp.repository;

import com.example.proyecto_dbp.entity.MarketplaceTransaction;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarketplaceTransactionRepository extends JpaRepository<MarketplaceTransaction, Long> {
    List<MarketplaceTransaction> findByBuyerId(Long buyerId);
    List<MarketplaceTransaction> findBySellerId(Long sellerId);
}
