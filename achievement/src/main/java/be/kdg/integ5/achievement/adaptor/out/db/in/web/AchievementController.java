package be.kdg.integ5.achievement.adaptor.out.db.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/achievement")
public class AchievementController {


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


}
