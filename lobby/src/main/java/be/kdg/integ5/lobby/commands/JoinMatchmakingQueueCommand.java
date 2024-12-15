package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record JoinMatchmakingQueueCommand(UUID playerId, UUID gameId) {
}
