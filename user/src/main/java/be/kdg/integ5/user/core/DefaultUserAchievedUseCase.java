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
        // log the class and the function name and the event
        System.out.println("Class: " + this.getClass().getName());
        System.out.println("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());
        System.out.println("Event: " + userAchievedSomethingEvent);

        achievementActivityCreatePort.createAchievementForUser(
                userAchievedSomethingEvent.userId(),
                userAchievedSomethingEvent.achievementId(),
                userAchievedSomethingEvent.achievementName(),
                userAchievedSomethingEvent.points(),
                userAchievedSomethingEvent.timestamp(),
                userAchievedSomethingEvent.gameName());
    }
}
