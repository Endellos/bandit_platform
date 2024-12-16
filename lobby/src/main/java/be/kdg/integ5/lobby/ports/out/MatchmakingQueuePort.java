package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.domain.MatchingResult;

import java.util.UUID;

public interface MatchmakingQueuePort {

    MatchingResult addPlayerToQueue(UUID playerId, UUID gameId);
    boolean removePlayerFromQueue(UUID playerId);

}
