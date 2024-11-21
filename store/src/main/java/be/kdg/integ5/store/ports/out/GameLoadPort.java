package be.kdg.integ5.store.ports.out;

import be.kdg.integ5.store.domain.Game;

import java.util.UUID;

public interface GameLoadPort {
    Game loadGameByName(String gameName);
    Game loadGameById(UUID gameId);
}