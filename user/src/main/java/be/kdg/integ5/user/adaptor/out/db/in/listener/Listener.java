package be.kdg.integ5.user.adaptor.out.db.in.listener;
import be.kdg.integ5.user.port.out.UserSignUpUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import java.util.Map;
@Slf4j

public class Listener {

    private final UserSignUpUseCase userSignUpUseCase;

    public Listener(UserSignUpUseCase userSignUpUseCase) {
        this.userSignUpUseCase = userSignUpUseCase;
    }

    @RabbitListener(queues = "signup")
    public void handlekeycloakUserCreationevent(Map<String, Object> message) {

        String userId = (String) message.get("userId");
        String username = (String) message.get("username");
        String email = (String) message.get("email");
        String firstName = (String) message.get("firstName");
        String lastName = (String) message.get("lastName");

        log.info("Received message from keycloak: userId: {}, username: {}, email: {}, firstName: {}, lastName: {}",
                userId, username, email, firstName, lastName);
    }


    @RabbitListener(queues = "user_Bought_game")
    public void handleUserBoughtGameEvent(Map<String, Object> message) {
        String userId = (String) message.get("userId");
        String gameId = (String) message.get("gameId");
        String gameName = (String) message.get("gameName");
        String purchaseTimeStamp = (String) message.get("purchaseTimeStamp");
        log.info("Received message from keycloak: userId: {}, gameId: {}, gameName: {}, purchaseTimeStamp: {}",
                userId, gameId, gameName, purchaseTimeStamp);
    }
}
