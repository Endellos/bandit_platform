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
