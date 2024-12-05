package be.kdg.integ5.achievement.port.out;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import java.util.List;
import java.util.Map;

public interface GameAchievementPublishPort {
    void publishGameAchievement(Map<String, List<Achievement>> gameAchievements);
}
