package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.domain.Achievement;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import be.kdg.integ5.achievement.domain.UserGameActivity;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.out.*;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@Service
public class DefaultAchievementEvaluationForUserFinishedGameUseCase implements AchievementEvaluationForUserFinishedGameUseCase {
    private final UserFinishedGameActivityLoadPort usergameActivityLoadPortFinished;
    private final AchievementLoadPort achievementLoadPort;
    private final AchievementImmedietelyObtainedByUserPublishPort userAchievedSomethingPublishPort;
    private final AchievementsObtainedProjectionLoadPort achievementsObtainedProjectionLoadPort;
    private final AchievementsObtainedProjectionCreatePort achievementsObtainedProjectionCreatePort;

    public DefaultAchievementEvaluationForUserFinishedGameUseCase(UserFinishedGameActivityLoadPort usergameActivityLoadPortFinished,
                                                                  AchievementLoadPort achievementLoadPort,
                                                                  AchievementImmedietelyObtainedByUserPublishPort userAchievedSomethingPublishPort,
                                                                  AchievementsObtainedProjectionLoadPort achievementsObtainedProjectionLoadPort, AchievementsObtainedProjectionCreatePort achievementsObtainedProjectionCreatePort) {
        this.usergameActivityLoadPortFinished = usergameActivityLoadPortFinished;
        this.achievementLoadPort = achievementLoadPort;
        this.userAchievedSomethingPublishPort = userAchievedSomethingPublishPort;
        this.achievementsObtainedProjectionLoadPort = achievementsObtainedProjectionLoadPort;
        this.achievementsObtainedProjectionCreatePort = achievementsObtainedProjectionCreatePort;
    }
    @Override
    public void evaluateUserAchievements(GameTerminatedEvent event) {
        List<Achievement> achievements = achievementLoadPort.loadAchievementForGame(event.gameId());
        List<UserGameActivity> allGameActivitiesForThisUserTowardsThisGameAchievements =
                usergameActivityLoadPortFinished.loadUserGameActivity(event.userId(), event.gameId());

        for (Achievement a : achievements){
            if (a.calculateIfPlayerIsWorthyOfThisAchievementOrNot(allGameActivitiesForThisUserTowardsThisGameAchievements)){
                UUID achievementId = a.getAchievementId();
                UUID gameId = a.getGameId();
                String achievementName = a.getName();
                int points = a.getRewardPoints();
                LocalDateTime timestamp = LocalDateTime.now();
                UserAchievedSomethingEvent userAchievedSomethingEvent =
                        new UserAchievedSomethingEvent(event.userId(), achievementId, gameId, achievementName, points, timestamp.toString());

                AchievementObtainedProjection achievementObtainedProjection = achievementsObtainedProjectionLoadPort.loadAchievementsObtainedProjection(event.userId(), event.gameId(), achievementId);
                if (achievementObtainedProjection.getRecordId() == null){
                    achievementsObtainedProjectionCreatePort.createAchievementsObtainedProjection(event.userId(), event.gameId(), achievementId);
                    userAchievedSomethingPublishPort.publishUserAchievedSomethingEvent(userAchievedSomethingEvent);
                }

            }
        }
    }
}