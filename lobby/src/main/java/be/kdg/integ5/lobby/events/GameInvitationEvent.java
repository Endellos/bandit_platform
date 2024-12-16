package be.kdg.integ5.lobby.events;

import java.util.UUID;

public record GameInvitationEvent(UUID roomId, String inviterUsername, String gameName) {
}
