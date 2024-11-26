package be.kdg.integ5.user.core;

import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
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
    public void userAchieved(UserAchievedSomethingEvent userAchievedSomethingEvent) {
        achievementCreatePort.createAchievement(
                userAchievedSomethingEvent.userId(),
                userAchievedSomethingEvent.achievementId(),
                userAchievedSomethingEvent.achievementName(),
                userAchievedSomethingEvent.points(),
                userAchievedSomethingEvent.timestamp());
    }
}
