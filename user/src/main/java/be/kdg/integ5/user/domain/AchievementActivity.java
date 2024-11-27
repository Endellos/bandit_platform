package be.kdg.integ5.user.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record AchievementActivity (
        UUID userId,
        UUID achievementId,
        String achievementName,
        String gameName,
        LocalDateTime timestamp){}
