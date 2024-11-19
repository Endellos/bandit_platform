package be.kdg.integ5.store.ports.in;
import java.util.UUID;

public interface SellGameUseCase {
    void purchaseGame(UUID gameId);
}
