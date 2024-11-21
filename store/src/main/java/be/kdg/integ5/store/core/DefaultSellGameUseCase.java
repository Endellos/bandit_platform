package be.kdg.integ5.store.core;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.SellGameUseCase;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultSellGameUseCase implements SellGameUseCase {

    private final GameLoadPort gameLoadPort;

    public DefaultSellGameUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public void sellThisGame(SellGameCommand command) {
        Game game = gameLoadPort.loadGameById(command.gameId());
        System.out.println("Game " + game.getName() + " is sold to user with id " + command.userId());


    }
}
