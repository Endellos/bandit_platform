package be.kdg.integ5.achievement.port.out;

import java.util.UUID;

public interface AchievementsObtainedProjectionCreatePort {
    void createAchievementsObtainedProjection(UUID achievementId, UUID gameId, UUID userId, String gameName);
}
