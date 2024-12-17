package be.kdg.integ5.lobby.adaptor.out.amqp;

import be.kdg.integ5.common.events.EventCatalog;
import be.kdg.integ5.common.events.EventHeader;
import be.kdg.integ5.common.events.EventMessage;
import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.ports.out.MatchmakingPort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MatchmakingAmqpPort implements MatchmakingPort {
    private final RabbitTemplate template;

    private final Logger logger = org.slf4j.LoggerFactory.getLogger(MatchmakingAmqpPort.class);
    private final ObjectMapper objectMapper;
    public MatchmakingAmqpPort(RabbitTemplate template, ObjectMapper objectMapper) {
        this.template = template;
        this.objectMapper = objectMapper;
    }

    @Override
    public void handelMatchFound(String gameRoutingKey, String gameUrl,CreateGameSessionCommand createGameSessionCommand) {
        String routingKey = constructRoutingKey(gameRoutingKey);

        // Create the EventHeader
        var eventHeader = EventHeader.builder()
                .eventID(UUID.randomUUID())
                .eventCatalog(EventCatalog.START_GAME_SESSION)
                .build();

        // Create the EventBody using the CreateGameSessionCommand
        try {
            var eventBody = createGameSessionCommand;


            // Send the message
            var message = EventMessage.builder().eventHeader(eventHeader).eventBody(objectMapper.writeValueAsString(eventBody)).build();


            template.convertAndSend("lobby_exchange",routingKey, message);
            logger.info("Sent message to matchmaking: {}", message);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private String constructRoutingKey(String gameKey) {
        return "game." + gameKey + ".matchmaking";
    }
}
