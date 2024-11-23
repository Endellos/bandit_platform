package be.kdg.integ5.store.core;

import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreSingleGameInfoQuery;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultStoreSingleGameInfoQuery implements StoreSingleGameInfoQuery {

    private final GameLoadPort gameLoadPort;

    public DefaultStoreSingleGameInfoQuery(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public Game showGameDetail(String gameName) {
        Game game = gameLoadPort.loadGameByName(gameName);
        if (game == null) {
            throw new IllegalArgumentException("Game not found");
        }
        return game;
    }
}
