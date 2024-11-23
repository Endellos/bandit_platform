package be.kdg.integ5.store.ports.out;

import java.util.UUID;

public interface GameRemovePort {
    void removeGame(UUID gameId);
}
