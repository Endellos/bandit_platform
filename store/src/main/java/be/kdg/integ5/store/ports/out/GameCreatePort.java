package be.kdg.integ5.store.ports.out;

import be.kdg.integ5.store.domain.Game;

import java.util.UUID;

public interface GameCreatePort {

    void createGame(Game game);

    Game loadGameById(UUID gameId);
}
