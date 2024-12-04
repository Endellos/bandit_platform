package be.kdg.integ5.achievement.core;
import be.kdg.integ5.achievement.port.in.SendAllGameAchievementsToUserUseCase;
import be.kdg.integ5.achievement.port.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.out.GameAchievementPublishPort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Slf4j
@Service
public class DefaultSendAllGameAchievementsToUserUseCase implements SendAllGameAchievementsToUserUseCase {

    private final AchievementLoadPort achievementLoadPort;
    private final GameAchievementPublishPort gameAchievementPublishPort;


    public DefaultSendAllGameAchievementsToUserUseCase(AchievementLoadPort achievementLoadPort,
                                                       GameAchievementPublishPort gameAchievementPublishPort) {
        this.achievementLoadPort = achievementLoadPort;
        this.gameAchievementPublishPort = gameAchievementPublishPort;
    }

//    @Override
//    public Map<String, List<Achievement>> sendAllGameAchievementsToUser(List<UUID> userIds) {
//        final Map<UUID, List<Achievement>> userAchievements = new HashMap<>();
//        for (UUID userId : userIds) {
//            List<Achievement> achievements = achievementLoadPort.loadAchievementForGame(userId);
//            userAchievements.put(userId, achievements);
//        }
//        gameAchievementPublishPort.publishGameAchievement(userAchievements);
//        return null;
//    }

    @Override
    public void sendAllGameAchievementsToUserForEachGame(List<String> games) {
        Map<String, List<Achievement>> userAchievements = new HashMap<>();
        for (String game : games) {
            List<Achievement> achievements = achievementLoadPort.loadAllAchievementsForThisGame(game);
            userAchievements.put(game, achievements);
        }
        gameAchievementPublishPort.publishGameAchievement(userAchievements);
    }
}