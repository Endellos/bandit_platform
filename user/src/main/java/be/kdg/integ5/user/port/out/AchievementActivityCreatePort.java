package be.kdg.integ5.user.port.out;

import java.util.UUID;

public interface AchievementActivityCreatePort {
    void createAchievement(UUID userId, UUID achievementId, String achievementName, int points, String timestamp, String gameName, String ImageUrl);
}
