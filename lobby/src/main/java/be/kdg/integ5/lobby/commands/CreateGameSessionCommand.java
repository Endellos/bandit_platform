package be.kdg.integ5.lobby.commands;

import be.kdg.integ5.lobby.commands.dtos.PlayerDto;

import java.util.UUID;

public record CreateGameSessionCommand(PlayerDto player1, PlayerDto player2) {
}
