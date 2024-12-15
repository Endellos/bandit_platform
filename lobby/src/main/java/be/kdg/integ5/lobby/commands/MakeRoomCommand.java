package be.kdg.integ5.lobby.commands;

import java.util.UUID;

public record MakeRoomCommand(UUID inviterId, UUID inviteeId, UUID gameId) {
}
