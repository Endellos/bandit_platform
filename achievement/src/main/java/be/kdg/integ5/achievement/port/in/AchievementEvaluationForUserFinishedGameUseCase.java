package be.kdg.integ5.achievement.port.in;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
public interface AchievementEvaluationForUserFinishedGameUseCase {
    void evaluateUserAchievements(GameTerminatedEvent event) throws Exception;
}
