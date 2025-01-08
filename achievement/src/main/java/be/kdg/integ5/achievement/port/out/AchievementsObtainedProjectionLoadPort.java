package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;

import java.util.List;
import java.util.UUID;
public interface AchievementsObtainedProjectionLoadPort {
    AchievementObtainedProjection loadAchievementsObtainedProjection(UUID userId, UUID achievementId);
    List<AchievementObtainedProjection> loadAllAchievementsObtainedProjection(UUID userId, String gameId, UUID achievementId);

}
