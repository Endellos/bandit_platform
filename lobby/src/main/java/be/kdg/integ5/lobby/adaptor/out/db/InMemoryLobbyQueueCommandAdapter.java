package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.doamin.MatchingResult;
import be.kdg.integ5.lobby.doamin.MatchmakingQueue;
import be.kdg.integ5.lobby.ports.out.LobbyQueueCommandPort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class InMemoryLobbyQueueCommandAdapter implements LobbyQueueCommandPort {

    private final MatchmakingQueue matchmakingQueue;

    // Use the domain's singleton instance
    public InMemoryLobbyQueueCommandAdapter() {
        this.matchmakingQueue = MatchmakingQueue.getInstance();
    }
    @Override
    public MatchingResult addPlayerToQueue(UUID playerId, UUID gameId) {
        return matchmakingQueue.addPlayerToQueue(playerId, gameId);
    }

    @Override
    public void removePlayerFromQueue(UUID playerId) {
        matchmakingQueue.removePlayerFromQueue(playerId);
    }


}
