package be.kdg.integ5.store.core;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreAllGamesInforQuery;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultStoreGetAllGamesInfoUseCase implements StoreAllGamesInforQuery {

    private final GameLoadPort gameLoadPort;

    public DefaultStoreGetAllGamesInfoUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public List<Game> getGamesInfo() {
        return gameLoadPort.loadGames();
    }
}