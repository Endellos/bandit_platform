package be.kdg.integ5.store.ports.in;

import be.kdg.integ5.store.domain.Game;

import java.util.UUID;

public interface StoreSingleGameInfoQuery {
    Game getGameInfo(String gameName);
    Game getGameInfo(UUID gameId);
}
