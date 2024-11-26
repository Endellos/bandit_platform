package be.kdg.integ5.user.port.out;

import java.util.UUID;

public interface AchievementCreatePort {
    void createAchievement(UUID userId, UUID achievementId, String achievementName, int points, String timestamp);
}
