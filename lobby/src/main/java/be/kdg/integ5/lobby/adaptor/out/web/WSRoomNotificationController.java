package be.kdg.integ5.lobby.adaptor.out.web;

import be.kdg.integ5.lobby.events.GameInvitationEvent;
import be.kdg.integ5.lobby.ports.out.RoomNotificationPort;
import org.slf4j.Logger;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class WSRoomNotificationController implements RoomNotificationPort {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(WSRoomNotificationController.class);



    private final SimpMessagingTemplate messagingTemplate;

    public WSRoomNotificationController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }


    @Override
    public void notifyInvitee(GameInvitationEvent gameInvitationEvent, UUID inviteeId) {

        messagingTemplate.convertAndSend("/user/"+inviteeId+"/invitation",gameInvitationEvent);
        logger.info("Game invitation event sent to websocket");
    }

    @Override
    public void notifyInviteeAccepted(String roomId, UUID playerId) {

    }

    @Override
    public void notifyInviteeDeclined(String roomId, UUID playerId) {

    }
}
