package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.doamin.MatchingResult;

import java.util.UUID;

public interface LobbyQueueCommandPort {

    MatchingResult addPlayerToQueue(UUID playerId, UUID gameId);
    void removePlayerFromQueue(UUID playerId);

}
