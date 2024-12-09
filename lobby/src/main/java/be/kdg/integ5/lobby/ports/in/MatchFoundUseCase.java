package be.kdg.integ5.lobby.ports.in;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;

public interface MatchFoundUseCase {
    void matchFound(CreateGameSessionCommand createGameSessionCommand);
}
