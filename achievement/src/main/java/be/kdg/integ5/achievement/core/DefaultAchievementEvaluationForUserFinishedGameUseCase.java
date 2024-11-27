package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.core.util.JsonUtil;
import be.kdg.integ5.achievement.domain.Achievement;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserPublishPort;
import be.kdg.integ5.achievement.port.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionCreatePort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionLoadPort;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
@Slf4j
@Service
public class DefaultAchievementEvaluationForUserFinishedGameUseCase implements AchievementEvaluationForUserFinishedGameUseCase {
    private final AchievementLoadPort achievementLoadPort;
    private final AchievementImmedietelyObtainedByUserPublishPort userAchievedSomethingPublishPort;
    private final AchievementsObtainedProjectionLoadPort achievementsObtainedProjectionLoadPort;
    private final AchievementsObtainedProjectionCreatePort achievementsObtainedProjectionCreatePort;

    public DefaultAchievementEvaluationForUserFinishedGameUseCase(AchievementLoadPort achievementLoadPort, AchievementImmedietelyObtainedByUserPublishPort userAchievedSomethingPublishPort, AchievementsObtainedProjectionLoadPort achievementsObtainedProjectionLoadPort, AchievementsObtainedProjectionCreatePort achievementsObtainedProjectionCreatePort) {
        this.achievementLoadPort = achievementLoadPort;
        this.userAchievedSomethingPublishPort = userAchievedSomethingPublishPort;
        this.achievementsObtainedProjectionLoadPort = achievementsObtainedProjectionLoadPort;
        this.achievementsObtainedProjectionCreatePort = achievementsObtainedProjectionCreatePort;
    }

    @Override
    public void evaluateUserAchievements(GameTerminatedEvent event) throws Exception {
        List<Achievement> achievements = achievementLoadPort.loadAchievementForGame(event.gameId());

        boolean b = achievements.get(0).calculateIfPlayerIsWorthyOfThisAchievementOrNot(event);
        log.info("User has achieved the achievement: " + b);

//        for (Achievement a : achievements){
//            if (a.calculateIfPlayerIsWorthyOfThisAchievementOrNot(event)) {
//                log.debug("User has achieved the achievement: " + a.getName());

//                UUID achievementId = a.getAchievementId();
//                UUID gameId = a.getGameId();
//                String achievementName = a.getName();
//                LocalDateTime timestamp = LocalDateTime.now();
//
//                UserAchievedSomethingEvent userAchievedSomethingEvent = new UserAchievedSomethingEvent(event.userId(),
//                        achievementId, gameId, achievementName, 10, timestamp.toString());
//
//                AchievementObtainedProjection achievementObtainedProjection =
//                        achievementsObtainedProjectionLoadPort.loadAchievementsObtainedProjection(event.userId(), event.gameId(), achievementId);
//                if (achievementObtainedProjection.getRecordId() == null){
//                    achievementsObtainedProjectionCreatePort.createAchievementsObtainedProjection(event.userId(), event.gameId(), achievementId);
//                    userAchievedSomethingPublishPort.publishUserAchievedSomethingEvent(userAchievedSomethingEvent);
//                }

//            }
//        }
    }
}