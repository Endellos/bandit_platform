package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;

public interface JoinMatchmakingQueueUseCase {
    void joinMatchmakingQueue(JoinMatchmakingQueueCommand joinMatchmakingQueueCommand);
}
