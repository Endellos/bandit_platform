package be.kdg.integ5.achievement.port.out;

import java.util.UUID;

public interface AchievementsObtainedAndProjectedToThisBoundedContextCreatePort {
    void createAchievementsObtainedProjection(UUID achievementId, UUID gameId, UUID userId);
}
