package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record AnswerInviteCommand(UUID roomId, UUID playerId) {
}
