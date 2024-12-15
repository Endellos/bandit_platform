package be.kdg.integ5.lobby.adaptor.out.db;

import be.kdg.integ5.lobby.doamin.MatchingResult;
import be.kdg.integ5.lobby.doamin.MatchmakingQueue;
import be.kdg.integ5.lobby.ports.out.MatchmakingQueuePort;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class InMemoryMatchmakingQueueAdapter implements MatchmakingQueuePort {

    private final MatchmakingQueue matchmakingQueue;

    // Use the domain's singleton instance
    public InMemoryMatchmakingQueueAdapter() {
        this.matchmakingQueue = MatchmakingQueue.getInstance();
    }
    @Override
    public MatchingResult addPlayerToQueue(UUID playerId, UUID gameId) {
        return matchmakingQueue.addPlayerToQueue(playerId, gameId);
    }

    @Override
    public boolean removePlayerFromQueue(UUID playerId) {
        return matchmakingQueue.removePlayerFromQueue(playerId);
    }


}
