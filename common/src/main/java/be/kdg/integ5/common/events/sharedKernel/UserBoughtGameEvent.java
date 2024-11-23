package be.kdg.integ5.common.events.sharedKernel;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserBoughtGameEvent(
        UUID id,
        UUID userId,
        UUID gameId,
        String gameName,
        String description,
        String genre,
        double price,
        LocalDateTime date,
        int ageLimit
) {
}
