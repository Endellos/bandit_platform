package be.kdg.integ5.common.events.sharedKernel;

import java.util.UUID;

public record UserAchievedSomethingEvent(
        UUID userId,
        UUID achievementId,
        UUID gameId,
        String gameName,
        String achievementName,
        int points,
        String timestamp,
        String imageUrl
) {
}
