package be.kdg.integ5.lobby.adaptor.in.amqp;

import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.lobby.ports.in.GameBoughtUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class GameBoughtAMQPListener {

    private final GameBoughtUseCase gameBoughtUseCase;

    public GameBoughtAMQPListener(GameBoughtUseCase gameBoughtUseCase) {
        this.gameBoughtUseCase = gameBoughtUseCase;
    }

    @RabbitListener(queues = "user_bought_game_lobby_q")
    public void listenGameBought(UserBoughtGameEvent event) {
        log.info("Received GameBoughtEvent: {}", event);
        gameBoughtUseCase.handleGameBought(event);
    }
}
