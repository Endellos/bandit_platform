package be.kdg.integ5.user.domain;
import java.time.LocalDateTime;
import java.util.UUID;
public record UserAchievementActivity(
        UUID id,
        UUID userId,
        UUID achievementId,
        UUID gameId,
        String achievementName,
        LocalDateTime achievementTimestamp
) {}