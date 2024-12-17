package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.commands.JoinMatchmakingQueueCommand;
import be.kdg.integ5.lobby.commands.dtos.PlayerDto;
import be.kdg.integ5.lobby.domain.MatchingResult;
import be.kdg.integ5.lobby.exceptions.PlayerDoesNotOwnGameException;
import be.kdg.integ5.lobby.exceptions.PlayerNotInQueueException;
import be.kdg.integ5.lobby.ports.in.MatchmakingQueueCommandUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.ports.out.MatchmakingPort;
import be.kdg.integ5.lobby.ports.out.MatchmakingQueuePort;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class DefaultMatchmakingQueueCommandUseCase implements MatchmakingQueueCommandUseCase {


    private final MatchmakingQueuePort matchmakingQueuePort;

    private final PlayerDataPort playerDataPort;

    private final List<MatchmakingPort> matchmakingPorts;

    private final GamePort gamePort;
    public DefaultMatchmakingQueueCommandUseCase(MatchmakingQueuePort lobbyQueueCommandPort, PlayerDataPort playerDataPort, List<MatchmakingPort> matchmakingPorts, GamePort gamePort) {
        this.matchmakingQueuePort = lobbyQueueCommandPort;

        this.playerDataPort = playerDataPort;
        this.matchmakingPorts = matchmakingPorts;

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

            var game = gamePort.getGame(match.gameId()).orElseThrow();
//            notify players
            for (MatchmakingPort matchmakingPort : matchmakingPorts) {
                matchmakingPort.handelMatchFound(game.getRoutingKey(), game.getUrl(), createGameSessionCommand(match));
            }
        }
    }

    @Override
    public void leaveMatchmakingQueue(UUID userId) {


        boolean isSuccessful = matchmakingQueuePort.removePlayerFromQueue(userId);
        if (!isSuccessful) {
            throw new PlayerNotInQueueException("Player is not in queue");
        }
        log.info("Player with id {} left the queue", userId);

    }


    private CreateGameSessionCommand createGameSessionCommand(MatchingResult match) {
       PlayerDto player1 = new PlayerDto(match.player1Id(), playerDataPort.getUsername(match.player1Id()));
        PlayerDto player2 = new PlayerDto(match.player2Id(), playerDataPort.getUsername(match.player2Id()));

         return new CreateGameSessionCommand(player1, player2);

    }
}
