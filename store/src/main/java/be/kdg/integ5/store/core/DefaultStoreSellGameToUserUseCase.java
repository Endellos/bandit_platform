package be.kdg.integ5.store.core;
import be.kdg.integ5.common.events.sharedKernel.UserBoughtGameEvent;
import be.kdg.integ5.store.commands.SellGameCommand;
import be.kdg.integ5.store.domain.Game;
import be.kdg.integ5.store.ports.in.StoreSellGameToUserUseCase;
import be.kdg.integ5.store.ports.out.GameLoadPort;
import be.kdg.integ5.store.ports.out.GameWasBoughtPublishPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;
@Slf4j
@Service
public class DefaultStoreSellGameToUserUseCase implements StoreSellGameToUserUseCase {
    private final GameLoadPort gameLoadPort;
    private final GameWasBoughtPublishPort gameWasBoughtPublishPort;
    public DefaultStoreSellGameToUserUseCase(GameLoadPort gameLoadPort, GameWasBoughtPublishPort gameWasBoughtPublishPort) {
        this.gameLoadPort = gameLoadPort;
        this.gameWasBoughtPublishPort = gameWasBoughtPublishPort;
    }

    @Override
    public void sellThisGame(SellGameCommand command) {
        Game game = gameLoadPort.loadGameById(command.gameId());
        log.info("Game loaded: {}", game);

        UserBoughtGameEvent event = new UserBoughtGameEvent(UUID.randomUUID(), command.userId(), game.getId(), game.getName(), game.getDescription(), game.getGenre().name(), game.getPrice(), LocalDateTime.now(), game.getAgeLimit());

        log.info("Game was bought: {}", event);
        gameWasBoughtPublishPort.publishGameWasBought(event);
    }
}