package be.kdg.integ5.store.core;

import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreSingleGameInfoQuery;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class DefaultStoreSingleGameInfoQuery implements StoreSingleGameInfoQuery {

    private final GameLoadPort gameLoadPort;

    public DefaultStoreSingleGameInfoQuery(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public Game getGameInfo(String gameName) {
        return gameLoadPort.loadGameByName(gameName);
    }

    @Override
    public Game getGameInfo(UUID gameId) {
        return gameLoadPort.loadGameById(gameId);
    }


}
