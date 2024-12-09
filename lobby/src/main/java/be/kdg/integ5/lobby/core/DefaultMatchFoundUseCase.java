package be.kdg.integ5.lobby.core;

import be.kdg.integ5.lobby.commands.CreateGameSessionCommand;
import be.kdg.integ5.lobby.ports.in.MatchFoundUseCase;
import org.springframework.stereotype.Service;

@Service
public class DefaultMatchFoundUseCase implements MatchFoundUseCase {


    @Override
    public void matchFound(CreateGameSessionCommand createGameSessionCommand) {

    }
}
