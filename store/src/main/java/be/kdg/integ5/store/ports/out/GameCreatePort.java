package be.kdg.integ5.store.ports.out;

import be.kdg.integ5.store.domain.Game;

public interface GameCreatePort {

    void createGame(Game game);
}
