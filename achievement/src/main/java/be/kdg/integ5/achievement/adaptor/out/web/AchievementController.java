package be.kdg.integ5.achievement.adaptor.out.web;
import be.kdg.integ5.achievement.port.in.AchievementEvaluationForUserFinishedGameUseCase;
import be.kdg.integ5.common.events.sharedKernel.GameTerminatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
@Slf4j
@RestController
@RequestMapping("/achievement")
public class AchievementController {

    private final AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase;

    public AchievementController(AchievementEvaluationForUserFinishedGameUseCase achievementEvaluationForUserFinishedGameUseCase) {
        this.achievementEvaluationForUserFinishedGameUseCase = achievementEvaluationForUserFinishedGameUseCase;
    }


    //http://localhost:8093/api/achievement
    public String hello() {
        return "Hello, Achievement!";
    }

    //admin
    public ResponseEntity<HttpStatus> addNewAchievement() {
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    //player
    public ResponseEntity<HttpStatus> assignAchievementToPlayer() {
        return new ResponseEntity<>(HttpStatus.OK);
    }

    //not clear right now, maybe game bounded context role
    public ResponseEntity<HttpStatus> fetchAchievements() {
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @PostMapping("/termination")
    public void getUserAchievements(@RequestBody GameTerminatedEvent event) {
        achievementEvaluationForUserFinishedGameUseCase.evaluateUserAchievements(event);
        log.info("User achievements evaluated for gameId: {} and userId: {}", event.gameId(), event.userId());
    }
}