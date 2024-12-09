package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.JoinLobbyQueueCommand;

public interface JoinLobbyQueueUseCase {
    void joinLobbyQueue(JoinLobbyQueueCommand joinLobbyQueueCommand);
}
