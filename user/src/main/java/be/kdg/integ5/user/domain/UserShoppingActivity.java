package be.kdg.integ5.user.domain;
import java.time.LocalDateTime;
import java.util.UUID;

public record UserShoppingActivity(
        UUID UserId,
        UUID gameId,
        LocalDateTime purchaseTimeStamp,
        String gameName)
{}

