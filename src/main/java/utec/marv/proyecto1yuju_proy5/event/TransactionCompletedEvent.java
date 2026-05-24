package utec.marv.proyecto1yuju_proy5.event;

import java.math.BigDecimal;

public record TransactionCompletedEvent(Long transactionId, String buyerEmail, String materialTitle, BigDecimal amount) {
}
