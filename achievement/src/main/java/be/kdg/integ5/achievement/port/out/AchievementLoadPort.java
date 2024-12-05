package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import java.util.List;
import java.util.UUID;

public interface AchievementLoadPort {
    List<Achievement> loadAchievementForGame(UUID gameId);
    List<Achievement> loadAllAchievementsForThisGame(String gameName);
}
