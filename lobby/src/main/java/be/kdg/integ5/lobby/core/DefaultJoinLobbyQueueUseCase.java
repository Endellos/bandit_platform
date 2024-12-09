package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.commands.JoinLobbyQueueCommand;
import be.kdg.integ5.lobby.ports.in.JoinLobbyQueueUseCase;
import be.kdg.integ5.lobby.ports.in.MatchFoundUseCase;
import be.kdg.integ5.lobby.ports.out.LobbyQueueCommandPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultJoinLobbyQueueUseCase implements JoinLobbyQueueUseCase {


    private final LobbyQueueCommandPort lobbyQueueCommandPort;
    private final MatchFoundUseCase matchFoundUseCase;

    public DefaultJoinLobbyQueueUseCase(LobbyQueueCommandPort lobbyQueueCommandPort, MatchFoundUseCase matchFoundUseCase) {
        this.lobbyQueueCommandPort = lobbyQueueCommandPort;
        this.matchFoundUseCase = matchFoundUseCase;
    }

    @Override
    public void joinLobbyQueue(JoinLobbyQueueCommand joinLobbyQueueCommand) {
        var match = lobbyQueueCommandPort.addPlayerToQueue(joinLobbyQueueCommand.playerId(), joinLobbyQueueCommand.gameId());
        if (match != null) {
            matchFoundUseCase.matchFound(new CreateGameSessionCommand(match.gameId(),match.player1Id(),match.player2Id()));
        }
    }
}
