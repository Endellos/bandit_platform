package be.kdg.integ5.achievement.core;
import be.kdg.integ5.achievement.domain.AchievementObtainedProjection;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.out.AchievementImmedietelyObtainedByUserPublishPort;
import be.kdg.integ5.achievement.port.out.AchievementLoadPort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionCreatePort;
import be.kdg.integ5.achievement.port.out.AchievementsObtainedProjectionLoadPort;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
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

        List<Achievement> achievements = achievementLoadPort.loadAchievementForGame(event.gameName());
        log.info("Achievements: " + achievements);

        for (Achievement achievement : achievements){
            if (achievement.calculateIfPlayerIsWorthyOfThisAchievementOrNot(event)) {
                UUID achievementId = achievement.getAchievementId();
                log.info("AchievementId: " + achievementId);
                UUID gameId = achievement.getGameId();
                log.info("GameId: " + gameId);
                String achievementName = achievement.getName();
                log.info("AchievementName: " + achievementName);
                String gameName = achievement.getGameName();
                log.info("GameName: " + gameName);

                UserAchievedSomethingEvent userAchievedSomethingEvent = new UserAchievedSomethingEvent(event.userId(), achievementId, gameId, gameName, achievementName, 10, LocalDateTime.now().toString());

                AchievementObtainedProjection achievementObtainedProjection = achievementsObtainedProjectionLoadPort.loadAchievementsObtainedProjection(achievementId, event.userId());
                log.info("AchievementObtainedProjection single each: " + achievementObtainedProjection);
//                List<AchievementObtainedProjection> achievementsObtainedProjections = achievementsObtainedProjectionLoadPort.loadAllAchievementsObtainedProjection(event.userId(), gameName, achievementId);
//                log.info("AchievementsObtainedProjections: " + achievementsObtainedProjections);

                if (achievementObtainedProjection.getRecordId() == null) {
                    achievementsObtainedProjectionCreatePort.createAchievementsObtainedProjection(achievementId, gameId, event.userId(), gameName);
                    userAchievedSomethingPublishPort.publishUserAchievedSomethingEvent(userAchievedSomethingEvent);
                }

            }
        }
    }
}