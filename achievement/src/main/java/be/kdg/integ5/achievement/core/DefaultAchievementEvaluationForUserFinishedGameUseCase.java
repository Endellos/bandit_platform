package be.kdg.integ5.achievement.core;

import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.in.out.UserGameActivityLoadPort;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import org.springframework.stereotype.Service;

@Service
public class DefaultAchievementEvaluationForUserFinishedGameUseCase implements AchievementEvaluationForUserFinishedGameUseCase {

    private final UserGameActivityLoadPort usergameActivityLoadPort;
    private final Achiev

    public DefaultAchievementEvaluationForUserFinishedGameUseCase(UserGameActivityLoadPort usergameActivityLoadPort) {
        this.usergameActivityLoadPort = usergameActivityLoadPort;
    }

    @Override
    public void evaluateGameSession(GameTerminatedEvent event) {

    }
}
