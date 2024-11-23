package be.kdg.integ5.store.ports.out;

import be.kdg.integ5.store.domain.Game;

import java.util.List;
import java.util.UUID;

public interface GameLoadPort {
    List<Game> loadGames();
    Game loadGameByName(String gameName);
    Game loadGameById(UUID gameId);
}