package be.kdg.integ5.user.domain;

import java.util.UUID;

public record AchievementActivity (
        UUID userId,
        UUID achievementId,
        String achievementName,
        int points,
        String timestamp){}
