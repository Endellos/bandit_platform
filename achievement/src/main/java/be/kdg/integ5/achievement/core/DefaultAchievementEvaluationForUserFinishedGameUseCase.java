package be.kdg.integ5.achievement.core;
import be.kdg.integ5.achievement.domain.Achievement;
import be.kdg.integ5.achievement.domain.UserGameActivity;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.in.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.in.out.UserAchievedSomethingPublishPort;
import be.kdg.integ5.achievement.port.in.out.UserGameActivityLoadPort;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@Service
public class DefaultAchievementEvaluationForUserFinishedGameUseCase implements AchievementEvaluationForUserFinishedGameUseCase {
    private final UserGameActivityLoadPort usergameActivityLoadPort;
    private final AchievementLoadPort achievementLoadPort;
    private final UserAchievedSomethingPublishPort userAchievedSomethingPublishPort;


    public DefaultAchievementEvaluationForUserFinishedGameUseCase(UserGameActivityLoadPort usergameActivityLoadPort,
                                                                  AchievementLoadPort achievementLoadPort,
                                                                  UserAchievedSomethingPublishPort userAchievedSomethingPublishPort) {
        this.usergameActivityLoadPort = usergameActivityLoadPort;
        this.achievementLoadPort = achievementLoadPort;
        this.userAchievedSomethingPublishPort = userAchievedSomethingPublishPort;
    }
    @Override
    public void evaluateGameSession(GameTerminatedEvent event) {
        List<Achievement> achievements = achievementLoadPort.loadAchievementForGame(event.gameId());
        List<UserGameActivity> allGameActivitiesForThisUserTowardsThisGameAchievements =
                usergameActivityLoadPort.loadUserGameActivity(event.userId(), event.gameId());

        for (Achievement a : achievements){
            if (a.calculateIfPlayerIsWorthyOfThisAchievementOrNot(allGameActivitiesForThisUserTowardsThisGameAchievements)){
                UUID achievementId = a.getAchievementId();
                UUID gameId = a.getGameId();
                String achievementName = a.getName();
                int points = a.getRewardPoints();
                LocalDateTime timestamp = LocalDateTime.now();
                UserAchievedSomethingEvent userAchievedSomethingEvent =
                        new UserAchievedSomethingEvent(event.userId(), achievementId, gameId, achievementName, points, timestamp.toString());
                userAchievedSomethingPublishPort.publishUserAchievedSomethingEvent(userAchievedSomethingEvent);
            }
        }
    }
}