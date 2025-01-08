package be.kdg.integ5.user.adaptor.in.listener;
import be.kdg.integ5.common.events.sharedKernel.Achievement;
import be.kdg.integ5.common.events.sharedKernel.UserAchievedSomethingEvent;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.user.core.commands.UserSignUpCommand;
import be.kdg.integ5.user.port.in.UserAchievedUseCase;
import be.kdg.integ5.user.port.in.UserBoughtNewGameUseCase;
import be.kdg.integ5.user.port.in.UserSignUpUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
@Slf4j
@Component
public class UserListener {

    private final UserBoughtNewGameUseCase userBoughtNewGameUseCase;
    private final UserAchievedUseCase userAchievedUseCase;

    public UserListener( UserBoughtNewGameUseCase userBoughtNewGameUseCase,
                        UserAchievedUseCase userAchievedUseCase) {
        this.userBoughtNewGameUseCase = userBoughtNewGameUseCase;
        this.userAchievedUseCase = userAchievedUseCase;
    }


    @RabbitListener(queues = "user_bought_game_user_q")
    public void handleUserBoughtGameEvent(UserBoughtGameEvent event) {
        userBoughtNewGameUseCase.boughtThisGame(event);
    }


    @RabbitListener(queues = "user_achieved_something_q")
    public void handleUserAchievedSomethingEvent(UserAchievedSomethingEvent event) {
        //log the class and the function name and the event
        log.info("Class: " + this.getClass().getName());
        log.info("Function: " + Thread.currentThread().getStackTrace()[1].getMethodName());
        log.info("Received UserAchievedSomethingEvent: {}", event);
        userAchievedUseCase.userAchieved(event);
    }


//    @RabbitListener(queues = "game_Achievment_incoming_data_q")
//    public void handleGameAchievementData(Map<String, List<Achievement>> event) {
//        log.info("Received GameAchievementData: ");
//        log.info(event.toString());
//        // i need a usecase here that is going to
//    }
}
//
//{"eventHeader":{"eventID":"decdf4be-9203-4d30-8a9a-f732f840cfc5","eventType":"GAME_OVER_PLAYER_ACHIEVEMENT_EVENT"},
//        "eventBody":"{"sessionId":"20187e37-ee39-41e2-9dff-339130100048","gameName":"BattleShip",
//        "playerId":"945b06c7-341b-4e07-b5de-e857d1bd052d","userPerformance":{"win":true,"misses":0,"hits":10,"duration":12}}"}
