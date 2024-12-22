package be.kdg.integ5.lobby.ports.out;



import be.kdg.integ5.lobby.domain.Game;

import java.util.Optional;
import java.util.UUID;

public interface GamePort {

    String getGameRoutingKey(UUID gameId);

    Optional<Game> getGame(UUID gameId);

    void addGame(Game game);

}
