package be.kdg.integ5.store.core;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreGamesInforQuery;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultStoreGetGamesInfoUseCase implements StoreGamesInforQuery {

    private final GameLoadPort gameLoadPort;

    public DefaultStoreGetGamesInfoUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public List<Game> getGamesInfo() {
        return gameLoadPort.loadGames();
    }
}