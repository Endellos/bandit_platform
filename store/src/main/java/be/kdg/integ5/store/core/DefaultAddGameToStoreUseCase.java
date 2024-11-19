package be.kdg.integ5.store.core;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.domain.Genre;
import be.kdg.integ5.store.ports.out.GameCreatePort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class DefaultAddGameToStoreUseCase implements be.kdg.integ5.store.ports.in.AddGameToStoreUseCase {

    private final be.kdg.integ5.store.ports.out.GameCreatePort gameCreatePort;

    public DefaultAddGameToStoreUseCase(GameCreatePort gameCreatePort) {
        this.gameCreatePort = gameCreatePort;
    }


    @Override
    public void saveGameMetaData(AddGameCommand command) {

        Game game = new Game(
                UUID.randomUUID(),
                command.name(),
                command.description(),
                Genre.valueOf(command.genre()),
                command.price(),
                command.releaseDate(),
                command.rating(),
                command.ageLimit()
        );

        gameCreatePort.createGame(game);
    }

    @Override
    public void saveGameJarFile(UUID gameId, String absolutePath) {
    }
}
