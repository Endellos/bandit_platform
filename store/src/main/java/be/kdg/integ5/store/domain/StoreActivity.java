package be.kdg.integ5.store.domain;
import java.time.LocalDateTime;
import java.util.UUID;
public record StoreActivity(
        UUID userId,
        UUID gameId,
        LocalDateTime purchaseTimeStamp,
        String gameName
) {
}
