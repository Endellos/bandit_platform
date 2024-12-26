package be.kdg.integ5.lobby.adaptor.in.amqp;

import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;
import be.kdg.integ5.lobby.ports.in.UserRegisteredUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserRegisteredAMQPListener {

    private final UserRegisteredUseCase userRegisteredUseCase;

    public UserRegisteredAMQPListener(UserRegisteredUseCase userRegisteredUseCase) {
        this.userRegisteredUseCase = userRegisteredUseCase;
    }

    @RabbitListener(queues = "user_signup_lobby_q")    public void handleUserRegisteredEvent(UserRegisteredEvent event) {
        log.info("Received UserRegisteredEvent: {}", event);
        userRegisteredUseCase.handleUserRegistered(event);
    }
}
