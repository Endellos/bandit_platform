package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record CreateGameSessionCommand(UUID gameId, UUID player1Id, UUID player2Id) {
}
