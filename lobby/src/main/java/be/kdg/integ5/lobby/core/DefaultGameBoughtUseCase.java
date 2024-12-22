package be.kdg.integ5.lobby.core;

import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.lobby.ports.in.GameBoughtUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DefaultGameBoughtUseCase implements GameBoughtUseCase {

    private final GamePort gamePort;
    private final PlayerDataPort playerDataPort;

    public DefaultGameBoughtUseCase(GamePort gamePort, PlayerDataPort playerDataPort) {
        this.gamePort = gamePort;
        this.playerDataPort = playerDataPort;
    }

    @Override
    public void handleGameBought(UserBoughtGameEvent event) {
        log.info("Handling GameBoughtEvent: {}", event);
        var player = playerDataPort.getPlayerWithGames(event.userId()).orElseThrow();
        var game = gamePort.getGame(event.gameId()).orElseThrow();
        player.addGame(game);
        playerDataPort.savePlayer(player);

    }
}
