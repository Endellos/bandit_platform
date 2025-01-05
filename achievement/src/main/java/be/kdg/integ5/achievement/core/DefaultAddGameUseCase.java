package be.kdg.integ5.achievement.core;
import be.kdg.integ5.achievement.port.in.AddGameUseCase;
import be.kdg.integ5.achievement.port.out.CreateGamePort;
import org.springframework.stereotype.Service;
import java.util.UUID;
@Service
public class DefaultAddGameUseCase implements AddGameUseCase {

    private final CreateGamePort createGamePort;

    public DefaultAddGameUseCase(CreateGamePort createGamePort) {
        this.createGamePort = createGamePort;
    }

    @Override
    public void addGame(String gameName, UUID gameId) {
        createGamePort.createGame(gameName, gameId);
    }
}