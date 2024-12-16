package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.domain.Player;

import java.util.Optional;
import java.util.UUID;

public interface PlayerDataPort {
    boolean isPlayerOwnerOfGame(UUID playerId, UUID gameId);

    String getUsername(UUID playerId);

    Optional<Player> getPlayer(UUID playerId);
}
