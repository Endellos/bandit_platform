package be.kdg.integ5.achievement.port.in.out;
import be.kdg.integ5.achievement.domain.Achievement;
import java.util.List;
import java.util.UUID;

public interface AchievementLoadPort {
    List<Achievement> loadAchievementForGame(UUID gameId);
}
