package be.kdg.integ5.store.core;
import be.kdg.integ5.common.events.GameWasAddedEvent;
import be.kdg.integ5.store.commands.AddGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.domain.Genre;
import be.kdg.integ5.store.ports.in.StoreAddGameUseCase;
import be.kdg.integ5.store.ports.out.GameAddedPublishPort;
import be.kdg.integ5.store.ports.out.GameCreatePort;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
public class DefaultStoreAddGameUseCase implements StoreAddGameUseCase {

    private final GameCreatePort gameCreatePort;
    private final GameLoadPort gameLoadPort;
    private final GameAddedPublishPort gameAddedPublishPort;

    public DefaultStoreAddGameUseCase(GameCreatePort gameCreatePort, GameLoadPort gameLoadPort, GameAddedPublishPort gameAddedPublishPort) {
        this.gameCreatePort = gameCreatePort;
        this.gameLoadPort = gameLoadPort;
        this.gameAddedPublishPort = gameAddedPublishPort;
    }


    @Transactional
    @Override
    public void saveGameMetaData(AddGameCommand command) {
        Game game = new Game(UUID.randomUUID(), command.name(), command.description(), Genre.valueOf(command.genre()), command.price(), command.releaseDate(), command.rating(), command.ageLimit(), command.url());
        gameCreatePort.createGame(game);
        gameLoadPort.loadGameByName(command.name());
        game = gameLoadPort.loadGameByName(command.name());
        final GameWasAddedEvent gameWasAddedEvent = new GameWasAddedEvent(game.getId(), game.getName(), game.getDescription(), game.getGenre().name(), game.getPrice(), game.getReleaseDate(), game.getRating(), game.getAgeLimit(), game.getUrl());
        gameAddedPublishPort.publishGameAddedEvent(gameWasAddedEvent);
        gameAddedPublishPort.publishGameAddedForAchievementBC(gameWasAddedEvent);
    }

}
