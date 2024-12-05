package be.kdg.integ5.store.ports.in;

import be.kdg.integ5.store.domain.Game;

public interface StoreSingleGameInfoQuery {
    Game getGameInfo(String gameName);
}
