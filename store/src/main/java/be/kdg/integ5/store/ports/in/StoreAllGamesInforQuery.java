package be.kdg.integ5.store.ports.in;

import be.kdg.integ5.store.domain.Game;

import java.util.List;

public interface StoreAllGamesInforQuery {
    List<Game> getGamesInfo();
}
