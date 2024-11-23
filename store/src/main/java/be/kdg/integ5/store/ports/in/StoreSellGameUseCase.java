package be.kdg.integ5.store.ports.in;
import be.kdg.integ5.store.commands.SellGameCommand;

public interface StoreSellGameUseCase {
    void sellThisGame(SellGameCommand command);
}
