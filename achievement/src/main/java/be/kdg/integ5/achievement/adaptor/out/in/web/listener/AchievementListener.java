package be.kdg.integ5.achievement.adaptor.out.in.web.listener;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
@Slf4j
public class AchievementListener {

    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;

    public AchievementListener(AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase) {
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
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


}
