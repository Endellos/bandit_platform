package be.kdg.integ5.store.core;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreRemoveGameUseCase;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import be.kdg.integ5.store.ports.out.GameRemovePort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DefaultStoreRemoveGameFromStoreUseCase implements StoreRemoveGameUseCase {

    private final GameLoadPort gameLoadPort;
    private final GameRemovePort gameRemovePort;

    public DefaultStoreRemoveGameFromStoreUseCase(GameLoadPort gameLoadPort, GameRemovePort gameRemovePort) {
        this.gameLoadPort = gameLoadPort;
        this.gameRemovePort = gameRemovePort;
    }

    @Override
    public void removeGame(UUID gameId) {
        Game game = gameLoadPort.loadGameById(gameId);
        if (game != null) {
            gameRemovePort.removeGame(gameId);
        }
    }
}
