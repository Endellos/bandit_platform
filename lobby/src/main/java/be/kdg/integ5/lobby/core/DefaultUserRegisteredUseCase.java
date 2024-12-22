package be.kdg.integ5.lobby.core;

import be.kdg.integ5.common.events.sharedKernel.UserRegisteredEvent;
import be.kdg.integ5.lobby.domain.Player;
import be.kdg.integ5.lobby.ports.in.UserRegisteredUseCase;
import be.kdg.integ5.lobby.ports.out.GamePort;
import be.kdg.integ5.lobby.ports.out.PlayerDataPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DefaultUserRegisteredUseCase implements UserRegisteredUseCase {

    private final PlayerDataPort playerDataPort;
    private final UUID battleshipId = UUID.fromString("1a2b3c4d-5678-90ab-cdef-1234567890ab");

    private final GamePort gamePort;

    public DefaultUserRegisteredUseCase(PlayerDataPort playerDataPort, GamePort gamePort) {
        this.playerDataPort = playerDataPort;
        this.gamePort = gamePort;
    }

    @Override
    public void handleUserRegistered(UserRegisteredEvent event) {

        var player = new Player(UUID.fromString(event.userId()), event.username());
        var battleship = gamePort.getGame(battleshipId).orElse(null);


        if (battleship != null) {
            player.addGame(battleship);
        }

        playerDataPort.savePlayer(player);



    }
}
