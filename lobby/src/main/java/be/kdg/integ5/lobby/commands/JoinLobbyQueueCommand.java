package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record JoinLobbyQueueCommand(UUID playerId, UUID gameId) {
}
