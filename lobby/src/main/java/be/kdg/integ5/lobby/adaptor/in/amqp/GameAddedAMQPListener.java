package be.kdg.integ5.lobby.adaptor.in.amqp;

import be.kdg.integ5.common.events.GameWasAddedEvent;
import be.kdg.integ5.lobby.ports.in.GameAddedUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class GameAddedAMQPListener {

    private final GameAddedUseCase gameAddedUseCase;

    public GameAddedAMQPListener(GameAddedUseCase gameAddedUseCase) {
        this.gameAddedUseCase = gameAddedUseCase;
    }

    @RabbitListener(queues = "store_added_game_q")
    public void listenGameAdded(GameWasAddedEvent event) {
        log.info("Received GameWasAddedEvent: {}", event);
        gameAddedUseCase.handleGameAdded(event);

    }
}
