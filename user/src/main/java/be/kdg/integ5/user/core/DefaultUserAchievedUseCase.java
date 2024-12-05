package be.kdg.integ5.user.core;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import be.kdg.integ5.user.port.in.UserAchievedUseCase;
import be.kdg.integ5.user.port.out.AchievementActivityCreatePort;
import org.springframework.stereotype.Service;
@Service
public class DefaultUserAchievedUseCase implements UserAchievedUseCase {

    private final AchievementActivityCreatePort achievementActivityCreatePort;

    public DefaultUserAchievedUseCase(AchievementActivityCreatePort achievementActivityCreatePort) {
        this.achievementActivityCreatePort = achievementActivityCreatePort;
    }

    @Override
    public void userAchieved(UserAchievedSomethingEvent userAchievedSomethingEvent) {
        achievementActivityCreatePort.createAchievement(
                userAchievedSomethingEvent.userId(),
                userAchievedSomethingEvent.achievementId(),
                userAchievedSomethingEvent.achievementName(),
                userAchievedSomethingEvent.points(),
                userAchievedSomethingEvent.timestamp(),
                userAchievedSomethingEvent.gameName(),
                "https://www.google.com");
    }
}
