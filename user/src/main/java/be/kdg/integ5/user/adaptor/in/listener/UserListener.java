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

    private final UserSignUpUseCase userSignUpUseCase;
    private final UserBoughtNewGameUseCase userBoughtNewGameUseCase;
    private final UserAchievedUseCase userAchievedUseCase;

    public UserListener(UserSignUpUseCase userSignUpUseCase, UserBoughtNewGameUseCase userBoughtNewGameUseCase,
                        UserAchievedUseCase userAchievedUseCase) {
        this.userSignUpUseCase = userSignUpUseCase;
        this.userBoughtNewGameUseCase = userBoughtNewGameUseCase;
        this.userAchievedUseCase = userAchievedUseCase;
    }


    @RabbitListener(queues = "signup")
    public void handleKeycloakUserCreationEvent(Map<String, Object> message) {
        String userId = (String) message.get("userId");
        String username = (String) message.get("username");
        String email = (String) message.get("email");
        String firstName = (String) message.get("firstName");
        String lastName = (String) message.get("lastName");

        log.info("Received Keycloak User Registration Event: userId: {}, username: {}, email: {}, firstName: {}, lastName: {}",
                userId, username, email, firstName, lastName);

        UserSignUpCommand userSignUpCommand = new UserSignUpCommand(userId, username, email, firstName, lastName);
        userSignUpUseCase.signUp(userSignUpCommand);
    }


    @RabbitListener(queues = "user_bought_game_q")
    public void handleUserBoughtGameEvent(UserBoughtGameEvent event) {
        userBoughtNewGameUseCase.boughtThisGame(event);
    }


    @RabbitListener(queues = "user_achieved_something_q")
    public void handleUserAchievedSomethingEvent(UserAchievedSomethingEvent event) {
        log.info("Received UserAchievedSomethingEvent: {}", event);
        userAchievedUseCase.userAchieved(event);
    }


    @RabbitListener(queues = "game_Achievment_incoming_data_q")
    public void handleGameAchievementData(Map<String, List<Achievement>> event) {
        log.info("Received GameAchievementData: ");
        log.info(event.toString());
        // i need a usecase here that is going to
    }
}