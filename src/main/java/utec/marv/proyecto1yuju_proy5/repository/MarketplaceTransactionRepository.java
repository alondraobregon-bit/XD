package utec.marv.proyecto1yuju_proy5.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import utec.marv.proyecto1yuju_proy5.entity.MarketplaceTransaction;

public interface MarketplaceTransactionRepository extends JpaRepository<MarketplaceTransaction, Long> {
    List<MarketplaceTransaction> findByBuyerId(Long buyerId);
    List<MarketplaceTransaction> findBySellerId(Long sellerId);
}
