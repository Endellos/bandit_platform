package be.kdg.integ5.lobby.adaptor.out.web;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.ports.out.MatchmakingPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class WSMatchmakingQueueAdaptor implements MatchmakingPort {

    private final SimpMessagingTemplate messagingTemplate;

    public WSMatchmakingQueueAdaptor(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public void handelMatchFound(String gameRoutingKey, String gameUrl,CreateGameSessionCommand createGameSessionCommand) {
        messagingTemplate.convertAndSend("/user/"+createGameSessionCommand.player1().uuid()+"/match", gameUrl);
        messagingTemplate.convertAndSend("/user/"+createGameSessionCommand.player2().uuid()+"/match", gameUrl);
        log.info("Match found and sent to websocket: {}", gameUrl);
    }
}
