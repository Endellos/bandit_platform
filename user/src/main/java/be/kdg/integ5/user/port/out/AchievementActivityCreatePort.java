package be.kdg.integ5.user.port.out;

import java.util.UUID;

public interface AchievementActivityCreatePort {
    void createAchievementForUser(UUID userId, UUID achievementId, String achievementName, int points, String timestamp, String gameName);
}
