package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record MakeRoomCommand(UUID player1Id, UUID player2Id, UUID gameId) {
}
