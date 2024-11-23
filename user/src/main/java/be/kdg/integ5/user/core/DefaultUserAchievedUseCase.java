package be.kdg.integ5.user.core;

import be.kdg.integ5.user.port.in.UserAchievedUseCase;
import be.kdg.integ5.user.port.out.AchievementCreatePort;
import org.springframework.stereotype.Service;

@Service
public class DefaultUserAchievedUseCase implements UserAchievedUseCase {
    private final AchievementCreatePort achievementCreatePort;

    public DefaultUserAchievedUseCase(AchievementCreatePort achievementCreatePort) {
        this.achievementCreatePort = achievementCreatePort;
    }

    @Override
    public void userAchieved(String userId, String achievementId, String achievementName, int points, String timestamp) {
        achievementCreatePort.createAchievement(userId, achievementId, achievementName, points, timestamp);
    }
}
