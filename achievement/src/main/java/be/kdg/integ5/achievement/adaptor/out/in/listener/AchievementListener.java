package be.kdg.integ5.achievement.adaptor.out.in.listener;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.in.AddGameUseCase;
import be.kdg.integ5.common.events.GameWasAddedEvent;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
@Slf4j
public class AchievementListener {

    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;
    private final AddGameUseCase addGameUseCase;


    public AchievementListener(AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase,
                               AddGameUseCase addGameUseCase) {
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
        this.addGameUseCase = addGameUseCase;
    }


    @RabbitListener(queues = "user_finished_game_session_q")
    public void handleUserAchievedSomethingEvent(final GameTerminatedEvent event) {
        log.info("Received UserAchievedSomethingEvent: {}", event);
        try {
            achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);
        } catch (Exception e) {
            log.error("Error while evaluating user achievements", e);
        }


    }

    @RabbitListener(queues = "store_added_game_in_achievement_q")
    public void handleGameAddedEvent(final GameWasAddedEvent event) {
        log.info("Received GameAddedEvent: {}", event);
        try {
            addGameUseCase.addGame(event.name(), event.id());
        } catch (Exception e) {
            log.error("Error while adding game", e);
        }
    }



}
