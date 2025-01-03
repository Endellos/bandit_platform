package be.kdg.integ5.lobby.ports.out;

import be.kdg.integ5.lobby.events.GameInvitationEvent;

import java.util.UUID;

public interface RoomNotificationPort {

    void notifyInvitee(GameInvitationEvent gameInvitationEvent, UUID inviteeId);

    void notifyInviteeAccepted(UUID roomId, UUID inviterId);

    void notifyInvitationDeclined(UUID roomId, UUID playerId);


}
