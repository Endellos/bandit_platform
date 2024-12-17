package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;

import java.util.UUID;

public interface MatchmakingQueueCommandUseCase {
    void joinMatchmakingQueue(JoinMatchmakingQueueCommand joinMatchmakingQueueCommand);
    void leaveMatchmakingQueue(UUID userId);
}
