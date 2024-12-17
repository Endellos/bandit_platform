package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;

public interface MatchmakingPort {
     void handelMatchFound(String gameRoutingKey,String gameUrl,CreateGameSessionCommand createGameSessionCommand);


}
