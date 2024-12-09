package be.kdg.integ5.lobby.adaptor.out.amqp;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.ports.out.MatchmakingPort;
import org.slf4j.Logger;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class MatchmakingAmqpPort implements MatchmakingPort {
    private final RabbitTemplate template;

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(MatchmakingAmqpPort.class);
    public MatchmakingAmqpPort(RabbitTemplate template) {
        this.template = template;
    }

    @Override
    public void handelMatchFound(CreateGameSessionCommand createGameSessionCommand) {

        logger.info("Sending message...");

    }
}
