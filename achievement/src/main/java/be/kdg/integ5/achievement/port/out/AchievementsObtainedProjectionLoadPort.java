package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import java.util.UUID;
public interface AchievementsObtainedProjectionLoadPort {
    AchievementObtainedProjection loadAchievementsObtainedProjection(UUID userId, UUID gameId, UUID achievementId);

}
