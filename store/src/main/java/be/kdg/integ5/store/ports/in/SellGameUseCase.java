package be.kdg.integ5.store.ports.in;
import be.kdg.integ5.store.commands.SellGameCommand;

import java.util.UUID;

public interface SellGameUseCase {
    void sellThisGame(SellGameCommand command);
}
