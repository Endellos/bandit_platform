package be.kdg.integ5.achievement.adaptor.out.in.web;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.achievement.port.in.AddGameAchievementUseCase;
import be.kdg.integ5.achievement.port.in.AddAchievementCommand;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@RequestMapping("/achievement")
public class AchievementController {

    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;
    private final AddGameAchievementUseCase addGameAchievementUseCase;

    public AchievementController(AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase,
                                 AddGameAchievementUseCase addGameAchievementUseCase) {
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
        this.addGameAchievementUseCase = addGameAchievementUseCase;
    }

    @PostMapping("/termination")
    public void getUserAchievements(@RequestBody GameTerminatedEvent event) throws Exception {
        log.info("Received game terminated event: " + event);
        achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);
    }

    @PostMapping("/add")
    public void addAchievement(@RequestBody AddAchievementCommand achievementObjectsList) {
        log.info("Received add achievement command: " + achievementObjectsList);
        addGameAchievementUseCase.addGameAchievement(achievementObjectsList);

    }
}