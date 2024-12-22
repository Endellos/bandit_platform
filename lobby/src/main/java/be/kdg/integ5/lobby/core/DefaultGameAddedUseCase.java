package be.kdg.integ5.lobby.core;

import be.kdg.integ5.common.events.GameWasAddedEvent;
import be.kdg.integ5.lobby.domain.Game;
import be.kdg.integ5.lobby.ports.in.GameAddedUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.util.RoutingKeyTransformer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DefaultGameAddedUseCase implements GameAddedUseCase {

    private final GamePort gamePort;



    public DefaultGameAddedUseCase(GamePort gamePort) {
        this.gamePort = gamePort;
    }

    @Override
    public void handleGameAdded(GameWasAddedEvent event) {

       var newGame = new Game(event.id(), event.name(), RoutingKeyTransformer.transform(event.name()),event.url());
         gamePort.addGame(newGame);

    }
}
