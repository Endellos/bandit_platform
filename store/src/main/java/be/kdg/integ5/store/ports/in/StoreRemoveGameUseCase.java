package be.kdg.integ5.store.ports.in;

import java.util.UUID;

public interface StoreRemoveGameUseCase {
    void removeGame(UUID gameId);
}
