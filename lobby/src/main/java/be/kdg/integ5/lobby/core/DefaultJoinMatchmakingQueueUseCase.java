package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;
import be.kdg.integ5.lobby.commands.dtos.PlayerDto;
import be.kdg.integ5.lobby.doamin.MatchingResult;
import be.kdg.integ5.lobby.doamin.Player;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.ports.in.JoinMatchmakingQueueUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.ports.out.MatchmakingPort;
import be.kdg.integ5.lobby.ports.out.MatchmakingQueuePort;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import org.springframework.stereotype.Service;

@Service
public class DefaultJoinMatchmakingQueueUseCase implements JoinMatchmakingQueueUseCase {


    private final MatchmakingQueuePort matchmakingQueuePort;

    private final PlayerDataPort playerDataPort;

    private final MatchmakingPort matchmakingPort;

    private final GamePort gamePort;
    public DefaultJoinMatchmakingQueueUseCase(MatchmakingQueuePort lobbyQueueCommandPort, PlayerDataPort playerDataPort, MatchmakingPort matchmakingPort, GamePort gamePort) {
        this.matchmakingQueuePort = lobbyQueueCommandPort;

        this.playerDataPort = playerDataPort;
        this.matchmakingPort = matchmakingPort;
        this.gamePort = gamePort;
    }

    @Override
    public void joinMatchmakingQueue(JoinMatchmakingQueueCommand joinMatchmakingQueueCommand) {
        boolean isPlayerOwnerOfGame = playerDataPort.isPlayerOwnerOfGame(joinMatchmakingQueueCommand.playerId(), joinMatchmakingQueueCommand.gameId());

        if (!isPlayerOwnerOfGame) {
            throw new PlayerDoesNotOwnGameException("Player is not owner of game");
        }

        var match = matchmakingQueuePort.addPlayerToQueue(joinMatchmakingQueueCommand.playerId(), joinMatchmakingQueueCommand.gameId());
        if (match != null) {

            var gameRoutingKey = gamePort.getGameRoutingKey(match.gameId());
          matchmakingPort.handelMatchFound(gameRoutingKey,createGameSessionCommand(match));
        }
    }


    private CreateGameSessionCommand createGameSessionCommand(MatchingResult match) {
       PlayerDto player1 = new PlayerDto(match.player1Id(), playerDataPort.getUsername(match.player1Id()));
        PlayerDto player2 = new PlayerDto(match.player2Id(), playerDataPort.getUsername(match.player2Id()));

         return new CreateGameSessionCommand(player1, player2);

    }
}
