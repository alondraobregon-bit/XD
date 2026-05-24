package utec.marv.proyecto1yuju_proy5.dto;

import com.example.proyecto_dbp.entity.PaymentMethod;
import com.example.proyecto_dbp.entity.PublicationStatus;
import com.example.proyecto_dbp.entity.TransactionStatus;
import com.example.proyecto_dbp.entity.TransactionType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public final class MarketplaceDtos {
    private MarketplaceDtos() {
    }

    public record CreateListingRequest(
            @NotNull Long materialId,
            @NotNull TransactionType transactionType,
            @NotNull @Min(0) Integer stock) {
    }

    public record UpdateListingRequest(
            @NotNull PublicationStatus publicationStatus,
            @NotNull @Min(0) Integer stock) {
    }

    public record ListingResponse(
            Long id,
            Long materialId,
            String materialTitle,
            TransactionType transactionType,
            PublicationStatus publicationStatus,
            Integer stock,
            Instant publishedAt,
            Long sellerId,
            String sellerUsername) {
    }

    public record PurchaseRequest(@NotNull PaymentMethod paymentMethod) {
    }

    public record TransactionResponse(
            Long id,
            Long buyerId,
            Long sellerId,
            Long materialId,
            String materialTitle,
            BigDecimal amount,
            PaymentMethod paymentMethod,
            TransactionStatus status,
            Instant transactionDate) {
    }
}
