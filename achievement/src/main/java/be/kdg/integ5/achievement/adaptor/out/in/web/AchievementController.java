package be.kdg.integ5.achievement.adaptor.out.in.web;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/achievement")
@CrossOrigin(origins = "https://mango-sky-053dae803.4.azurestaticapps.net")
public class AchievementController {

    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;

    public AchievementController(AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase) {
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
    }

    @PostMapping("/termination")
    public void getUserAchievements(@RequestBody GameTerminatedEvent event) throws Exception {
        log.info("Received game terminated event: " + event);
        achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);
    }
}