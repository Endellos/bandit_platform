package be.kdg.integ5.lobby.adaptor.out.web;

import be.kdg.integ5.lobby.events.GameInvitationEvent;
import be.kdg.integ5.lobby.ports.out.RoomNotificationPort;
import org.slf4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class WSRoomNotificationAdaptor implements RoomNotificationPort {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(WSRoomNotificationAdaptor.class);



    private final SimpMessagingTemplate messagingTemplate;

    public WSRoomNotificationAdaptor(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }


    @Override
    public void notifyInvitee(GameInvitationEvent gameInvitationEvent, UUID inviteeId) {

        messagingTemplate.convertAndSend("/user/"+inviteeId+"/invitation",gameInvitationEvent);
        logger.info("Game invitation event sent to websocket");
    }

    @Override
    public void notifyInviteeAccepted(UUID roomId, UUID playerId) {

    }

    @Override
    public void notifyInvitationDeclined(UUID roomId, UUID playerId) {
        messagingTemplate.convertAndSend("/user/"+playerId+"/invitation-declined", "Invitation declined");
        logger.info("Game invitation declined event sent to websocket");
    }
}
