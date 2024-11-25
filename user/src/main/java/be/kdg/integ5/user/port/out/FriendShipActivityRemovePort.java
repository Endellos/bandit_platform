package be.kdg.integ5.user.port.out;

import java.util.UUID;

public interface FriendShipActivityRemovePort {
    void removeFriendshipActivity(UUID inviterId, UUID inviteeId);
}
